package com.example.ui.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.media.SoundPool
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

private const val TAG = "QuizSoundEffects"
private const val SAMPLE_RATE = 44100

/**
 * Pure Android built-in PCM synthesizer backed by SoundPool (zero-latency, polyphonic, 100% offline)
 * with AudioTrack MODE_STATIC fallback. Zero external audio files required.
 */
object QuizSoundEffects {

    private val audioScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val initialized = AtomicBoolean(false)

    @Volatile
    private var soundPool: SoundPool? = null
    private val soundIds = ConcurrentHashMap<SoundType, Int>()
    private val loadedIds = ConcurrentHashMap.newKeySet<Int>()

    private enum class SoundType(val fileName: String, val defaultVolume: Float) {
        UI_CLICK("sfx_ui_click_v1.wav", 0.55f),
        NAV_TAB("sfx_nav_tab_v1.wav", 0.58f),
        SELECT("sfx_select_v1.wav", 0.48f),
        TOGGLE_ON("sfx_toggle_on_v1.wav", 0.52f),
        TOGGLE_OFF("sfx_toggle_off_v1.wav", 0.46f),
        CORRECT("sfx_correct_v1.wav", 0.72f),
        TYPO_CORRECT("sfx_typo_correct_v1.wav", 0.70f),
        WRONG("sfx_wrong_v1.wav", 0.68f),
        COMBO_LOW("sfx_combo_low_v1.wav", 0.74f),
        COMBO_HIGH("sfx_combo_high_v1.wav", 0.78f),
        STREAK("sfx_streak_v1.wav", 0.80f),
        SHOP_BUY("sfx_shop_buy_v1.wav", 0.74f),
        COIN_REWARD("sfx_coin_reward_v1.wav", 0.66f),
        QUIZ_COMPLETE("sfx_quiz_complete_v1.wav", 0.78f)
    }

    private data class ToneSpec(
        val freqHz: Double,
        val durationMs: Int,
        val startOffsetMs: Int,
        val gain: Double = 0.35,
        val useHarmonic: Boolean = true
    )

    // --- Synthesized PCM Buffers ---

    private val uiClickBuffer: ShortArray by lazy {
        // Ultra-short soft pop (~22 ms) with gentle downward pitch sweep
        synthesizePitchSweep(
            durationMs = 22,
            startFreqHz = 820.0,
            endFreqHz = 410.0,
            gain = 0.34,
            attackMs = 2.0,
            decayRate = 5.2,
            harmonicMix = 0.14
        )
    }

    private val navTabBuffer: ShortArray by lazy {
        // Slightly warmer soft woody pop (~24 ms) for bottom navigation tabs
        synthesizePitchSweep(
            durationMs = 24,
            startFreqHz = 590.0,
            endFreqHz = 320.0,
            gain = 0.36,
            attackMs = 2.2,
            decayRate = 4.6,
            harmonicMix = 0.18
        )
    }

    private val selectBuffer: ShortArray by lazy {
        // Crisp delicate tick (~18 ms) for quiz options, chips, and Tap-to-Translate
        synthesizePitchSweep(
            durationMs = 18,
            startFreqHz = 1040.0,
            endFreqHz = 640.0,
            gain = 0.28,
            attackMs = 1.5,
            decayRate = 5.8,
            harmonicMix = 0.10
        )
    }

    private val toggleOnBuffer: ShortArray by lazy {
        // Soft rising micro-pop (~24 ms)
        synthesizePitchSweep(
            durationMs = 24,
            startFreqHz = 520.0,
            endFreqHz = 880.0,
            gain = 0.30,
            attackMs = 2.0,
            decayRate = 4.2,
            harmonicMix = 0.15
        )
    }

    private val toggleOffBuffer: ShortArray by lazy {
        // Soft falling micro-pop (~24 ms)
        synthesizePitchSweep(
            durationMs = 24,
            startFreqHz = 700.0,
            endFreqHz = 380.0,
            gain = 0.28,
            attackMs = 2.0,
            decayRate = 4.6,
            harmonicMix = 0.12
        )
    }

    private val correctBuffer: ShortArray by lazy {
        synthesizeSequence(
            totalMs = 380,
            tones = listOf(
                // Cheerful rising chime (E5 -> A5 -> C#6 shimmer)
                ToneSpec(freqHz = 659.25, durationMs = 150, startOffsetMs = 0, gain = 0.32),
                ToneSpec(freqHz = 880.00, durationMs = 240, startOffsetMs = 85, gain = 0.36),
                ToneSpec(freqHz = 1108.73, durationMs = 200, startOffsetMs = 140, gain = 0.16)
            )
        )
    }

    private val typoCorrectBuffer: ShortArray by lazy {
        synthesizeSequence(
            totalMs = 360,
            tones = listOf(
                // Friendly warm two-note ding (D5 -> G5)
                ToneSpec(freqHz = 587.33, durationMs = 140, startOffsetMs = 0, gain = 0.30),
                ToneSpec(freqHz = 783.99, durationMs = 220, startOffsetMs = 95, gain = 0.34)
            )
        )
    }

    private val wrongBuffer: ShortArray by lazy {
        synthesizeSequence(
            totalMs = 340,
            tones = listOf(
                // Soft low descending thud (Eb3 -> C3)
                ToneSpec(freqHz = 155.56, durationMs = 140, startOffsetMs = 0, gain = 0.34, useHarmonic = false),
                ToneSpec(freqHz = 130.81, durationMs = 210, startOffsetMs = 105, gain = 0.32, useHarmonic = false)
            )
        )
    }

    private val comboLowBuffer: ShortArray by lazy {
        synthesizeSequence(
            totalMs = 420,
            tones = listOf(
                // Bright energetic triad sparkle (G5 -> B5 -> D6)
                ToneSpec(freqHz = 783.99, durationMs = 130, startOffsetMs = 0, gain = 0.30),
                ToneSpec(freqHz = 987.77, durationMs = 150, startOffsetMs = 70, gain = 0.32),
                ToneSpec(freqHz = 1174.66, durationMs = 240, startOffsetMs = 140, gain = 0.34)
            )
        )
    }

    private val comboHighBuffer: ShortArray by lazy {
        synthesizeSequence(
            totalMs = 500,
            tones = listOf(
                // Exciting high combo sparkle (A5 -> C#6 -> E6 -> A6)
                ToneSpec(freqHz = 880.00, durationMs = 120, startOffsetMs = 0, gain = 0.28),
                ToneSpec(freqHz = 1108.73, durationMs = 130, startOffsetMs = 60, gain = 0.30),
                ToneSpec(freqHz = 1318.51, durationMs = 150, startOffsetMs = 120, gain = 0.32),
                ToneSpec(freqHz = 1760.00, durationMs = 280, startOffsetMs = 185, gain = 0.24)
            )
        )
    }

    private val streakBuffer: ShortArray by lazy {
        synthesizeSequence(
            totalMs = 660,
            tones = listOf(
                // Warm celebratory streak fanfare (C5 -> E5 -> G5 -> B5 -> C6)
                ToneSpec(freqHz = 523.25, durationMs = 150, startOffsetMs = 0, gain = 0.28),
                ToneSpec(freqHz = 659.25, durationMs = 150, startOffsetMs = 80, gain = 0.28),
                ToneSpec(freqHz = 783.99, durationMs = 180, startOffsetMs = 160, gain = 0.30),
                ToneSpec(freqHz = 1046.50, durationMs = 380, startOffsetMs = 245, gain = 0.34),
                ToneSpec(freqHz = 1318.51, durationMs = 320, startOffsetMs = 280, gain = 0.18)
            )
        )
    }

    private val shopPurchaseBuffer: ShortArray by lazy {
        synthesizeSequence(
            totalMs = 390,
            tones = listOf(
                // Bright bell/register coin double-ding (B5 -> E6 + soft shimmer)
                ToneSpec(freqHz = 987.77, durationMs = 140, startOffsetMs = 0, gain = 0.30),
                ToneSpec(freqHz = 1318.51, durationMs = 270, startOffsetMs = 85, gain = 0.34),
                ToneSpec(freqHz = 1975.53, durationMs = 200, startOffsetMs = 95, gain = 0.12)
            )
        )
    }

    private val coinRewardBuffer: ShortArray by lazy {
        synthesizeSequence(
            totalMs = 300,
            tones = listOf(
                // Crisp reward chime (A5 -> D6)
                ToneSpec(freqHz = 880.00, durationMs = 110, startOffsetMs = 0, gain = 0.26),
                ToneSpec(freqHz = 1174.66, durationMs = 200, startOffsetMs = 70, gain = 0.30)
            )
        )
    }

    private val completeBuffer: ShortArray by lazy {
        synthesizeSequence(
            totalMs = 580,
            tones = listOf(
                // Celebratory ascending arpeggio (C5 -> E5 -> G5 -> C6)
                ToneSpec(freqHz = 523.25, durationMs = 140, startOffsetMs = 0, gain = 0.28),
                ToneSpec(freqHz = 659.25, durationMs = 140, startOffsetMs = 90, gain = 0.30),
                ToneSpec(freqHz = 783.99, durationMs = 150, startOffsetMs = 180, gain = 0.32),
                ToneSpec(freqHz = 1046.50, durationMs = 300, startOffsetMs = 270, gain = 0.36)
            )
        )
    }

    private fun bufferFor(type: SoundType): ShortArray = when (type) {
        SoundType.UI_CLICK -> uiClickBuffer
        SoundType.NAV_TAB -> navTabBuffer
        SoundType.SELECT -> selectBuffer
        SoundType.TOGGLE_ON -> toggleOnBuffer
        SoundType.TOGGLE_OFF -> toggleOffBuffer
        SoundType.CORRECT -> correctBuffer
        SoundType.TYPO_CORRECT -> typoCorrectBuffer
        SoundType.WRONG -> wrongBuffer
        SoundType.COMBO_LOW -> comboLowBuffer
        SoundType.COMBO_HIGH -> comboHighBuffer
        SoundType.STREAK -> streakBuffer
        SoundType.SHOP_BUY -> shopPurchaseBuffer
        SoundType.COIN_REWARD -> coinRewardBuffer
        SoundType.QUIZ_COMPLETE -> completeBuffer
    }

    /**
     * Generates and preloads all synthesized PCM tones into SoundPool once in the background
     * for ultra-low-latency polyphonic playback across the app.
     */
    fun initialize(context: Context) {
        if (!initialized.compareAndSet(false, true)) return
        val appContext = context.applicationContext
        audioScope.launch {
            try {
                val attrs = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
                val pool = SoundPool.Builder()
                    .setMaxStreams(8)
                    .setAudioAttributes(attrs)
                    .build()
                pool.setOnLoadCompleteListener { _, sampleId, status ->
                    if (status == 0) {
                        loadedIds.add(sampleId)
                    }
                }
                soundPool = pool

                val cacheDir = File(appContext.cacheDir, "sfx_synth").apply { mkdirs() }
                for (type in SoundType.entries) {
                    val file = File(cacheDir, type.fileName)
                    if (!file.exists() || file.length() <= 44L) {
                        writeWavFile(file, bufferFor(type), SAMPLE_RATE)
                    }
                    val id = pool.load(file.absolutePath, 1)
                    if (id != 0) {
                        soundIds[type] = id
                    }
                }
            } catch (e: Exception) {
                Log.w(TAG, "SoundPool init failed; will use AudioTrack fallback", e)
            }
        }
    }

    // --- Public API: Interactive UI Click Sounds ---

    fun playUiClick(enabled: Boolean = true) {
        if (!enabled) return
        playSound(SoundType.UI_CLICK)
    }

    fun playNavTab(enabled: Boolean = true) {
        if (!enabled) return
        playSound(SoundType.NAV_TAB)
    }

    fun playSelect(enabled: Boolean = true) {
        if (!enabled) return
        playSound(SoundType.SELECT)
    }

    fun playToggle(enabled: Boolean = true, turnedOn: Boolean) {
        if (!enabled) return
        playSound(if (turnedOn) SoundType.TOGGLE_ON else SoundType.TOGGLE_OFF)
    }

    // --- Public API: Quiz & Gamification Sounds ---

    fun playCorrect(enabled: Boolean = true, isTypoAccepted: Boolean = false) {
        if (!enabled) return
        playSound(if (isTypoAccepted) SoundType.TYPO_CORRECT else SoundType.CORRECT)
    }

    fun playWrong(enabled: Boolean = true) {
        if (!enabled) return
        playSound(SoundType.WRONG)
    }

    fun playCombo(enabled: Boolean = true, comboCount: Int = 2) {
        if (!enabled) return
        val type = if (comboCount >= 4) SoundType.COMBO_HIGH else SoundType.COMBO_LOW
        val rate = (1.0f + ((comboCount - 2).coerceIn(0, 5) * 0.045f)).coerceIn(0.95f, 1.25f)
        playSound(type, rate = rate)
    }

    fun playStreakCelebration(enabled: Boolean = true) {
        if (!enabled) return
        playSound(SoundType.STREAK)
    }

    fun playShopPurchase(enabled: Boolean = true) {
        if (!enabled) return
        playSound(SoundType.SHOP_BUY)
    }

    fun playCoinReward(enabled: Boolean = true) {
        if (!enabled) return
        playSound(SoundType.COIN_REWARD)
    }

    fun playQuizComplete(enabled: Boolean = true) {
        if (!enabled) return
        playSound(SoundType.QUIZ_COMPLETE)
    }

    // --- Playback Engine ---

    private fun playSound(type: SoundType, rate: Float = 1.0f) {
        val pool = soundPool
        val id = soundIds[type]
        if (pool != null && id != null && id in loadedIds) {
            val streamId = pool.play(
                id,
                type.defaultVolume,
                type.defaultVolume,
                1,
                0,
                rate
            )
            if (streamId != 0) return
        }
        // Zero-blocking fallback if SoundPool is still warming up or unavailable
        playBufferAsync(bufferFor(type))
    }

    // --- Waveform Synthesizers ---

    private fun synthesizePitchSweep(
        durationMs: Int,
        startFreqHz: Double,
        endFreqHz: Double,
        gain: Double,
        attackMs: Double,
        decayRate: Double,
        harmonicMix: Double
    ): ShortArray {
        val totalSamples = maxOf(1, (SAMPLE_RATE * durationMs) / 1000)
        val attackSamples = maxOf(1, ((SAMPLE_RATE * attackMs) / 1000.0).toInt())
        val fadeOutSamples = maxOf(1, (SAMPLE_RATE * 0.003).toInt())
        var phase = 0.0

        return ShortArray(totalSamples) { i ->
            val progress = i.toDouble() / totalSamples.toDouble()
            val freq = startFreqHz + (endFreqHz - startFreqHz) * progress
            phase += (2.0 * PI * freq) / SAMPLE_RATE

            val attackEnv = if (i < attackSamples) i.toDouble() / attackSamples else 1.0
            val decayEnv = exp(-decayRate * progress)
            val tailEnv = if (i >= totalSamples - fadeOutSamples) {
                (totalSamples - 1 - i).toDouble() / fadeOutSamples
            } else {
                1.0
            }
            val env = attackEnv * decayEnv * tailEnv

            val fundamental = sin(phase)
            val harmonic = sin(phase * 2.0) * harmonicMix * exp(-7.0 * progress)
            val sample = ((fundamental + harmonic) * env * gain).coerceIn(-0.98, 0.98)
            (sample * Short.MAX_VALUE).toInt().toShort()
        }
    }

    private fun synthesizeSequence(totalMs: Int, tones: List<ToneSpec>): ShortArray {
        val totalSamples = (SAMPLE_RATE * totalMs) / 1000
        val mix = DoubleArray(totalSamples)

        for (tone in tones) {
            val startIdx = (SAMPLE_RATE * tone.startOffsetMs) / 1000
            val durSamples = (SAMPLE_RATE * tone.durationMs) / 1000
            val attackSamples = maxOf(1, (SAMPLE_RATE * 0.008).toInt())

            for (i in 0 until durSamples) {
                val outIdx = startIdx + i
                if (outIdx !in 0 until totalSamples) continue

                val t = i.toDouble() / SAMPLE_RATE
                val progress = i.toDouble() / durSamples
                val env = if (i < attackSamples) {
                    i.toDouble() / attackSamples
                } else {
                    exp(-4.2 * progress)
                }

                val fundamental = sin(2.0 * PI * tone.freqHz * t)
                val overtone = if (tone.useHarmonic) {
                    0.22 * sin(2.0 * PI * (tone.freqHz * 2.0) * t) * exp(-6.0 * progress)
                } else {
                    0.18 * sin(2.0 * PI * (tone.freqHz * 1.5) * t)
                }
                mix[outIdx] += (fundamental + overtone) * env * tone.gain
            }
        }

        return ShortArray(totalSamples) { idx ->
            val clamped = mix[idx].coerceIn(-0.98, 0.98)
            (clamped * Short.MAX_VALUE).toInt().toShort()
        }
    }

    private fun writeWavFile(file: File, pcmData: ShortArray, sampleRate: Int) {
        val channels = 1
        val bitsPerSample = 16
        val byteRate = sampleRate * channels * bitsPerSample / 8
        val dataSize = pcmData.size * 2
        val totalSize = 36 + dataSize

        val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN).apply {
            put("RIFF".toByteArray(Charsets.US_ASCII))
            putInt(totalSize)
            put("WAVE".toByteArray(Charsets.US_ASCII))
            put("fmt ".toByteArray(Charsets.US_ASCII))
            putInt(16) // PCM chunk size
            putShort(1) // PCM format
            putShort(channels.toShort())
            putInt(sampleRate)
            putInt(byteRate)
            putShort((channels * bitsPerSample / 8).toShort())
            putShort(bitsPerSample.toShort())
            put("data".toByteArray(Charsets.US_ASCII))
            putInt(dataSize)
        }

        val dataBytes = ByteBuffer.allocate(dataSize).order(ByteOrder.LITTLE_ENDIAN)
        for (sample in pcmData) {
            dataBytes.putShort(sample)
        }

        FileOutputStream(file).use { out ->
            out.write(header.array())
            out.write(dataBytes.array())
        }
    }

    private fun playBufferAsync(samples: ShortArray) {
        audioScope.launch {
            var track: AudioTrack? = null
            try {
                val byteSize = samples.size * 2
                track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(SAMPLE_RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .setBufferSizeInBytes(byteSize)
                    .build()

                track.write(samples, 0, samples.size)
                track.play()

                val sleepMs = (samples.size * 1000L / SAMPLE_RATE) + 60L
                Thread.sleep(sleepMs)
            } catch (e: Exception) {
                Log.w(TAG, "Unable to play synthesized sound effect", e)
            } finally {
                try {
                    track?.stop()
                    track?.release()
                } catch (_: Exception) {
                }
            }
        }
    }
}
