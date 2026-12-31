package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueLight
import com.example.ui.theme.BrandTeal
import com.example.ui.theme.BrandTealLight
import kotlin.math.roundToInt
import kotlin.random.Random
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val SPLASH_STUDY_TIPS = listOf(
    "Menyiapkan materi grammar...",
    "Memuat Vocabulary Bank...",
    "Siap menjaga Streak belajarmu hari ini!",
    "Menyusun 7.444 soal latihan interaktif...",
    "Tip: Ketuk kata Inggris untuk terjemahan instan!",
    "Menyiapkan ringkasan Unit 1–140..."
)

@Composable
fun AnimatedSplashScreen(
    isAuthReady: Boolean,
    isDarkTheme: Boolean,
    onExitComplete: () -> Unit
) {
    // Random loading delay between 2000ms and 4000ms on each cold app launch
    val splashDurationMillis = remember { Random.nextLong(2000L, 4001L) }
    val shuffledTips = remember { SPLASH_STUDY_TIPS.shuffled() }
    val latestIsAuthReady by rememberUpdatedState(isAuthReady)
    val latestOnExitComplete by rememberUpdatedState(onExitComplete)

    // 1. Logo Scale Bounce & Soft Glow entry
    val logoScale = remember { Animatable(0.28f) }
    val logoAlpha = remember { Animatable(0f) }
    val glowEntry = remember { Animatable(0f) }

    // 2. Title & Subtitle Fade-In & Slide Up
    val titleAlpha = remember { Animatable(0f) }
    val titleSlidePx = remember { Animatable(52f) }
    val subtitleAlpha = remember { Animatable(0f) }
    val subtitleSlidePx = remember { Animatable(36f) }

    // 4. Progress bar & rotating tips
    val loadingProgress = remember { Animatable(0f) }
    val loadingSectionAlpha = remember { Animatable(0f) }
    var currentTipIndex by remember { mutableIntStateOf(0) }

    // 5. Exit Crossfade & Zoom-Out
    val exitAlpha = remember { Animatable(1f) }
    val exitScale = remember { Animatable(1f) }
    var isExiting by remember { mutableStateOf(false) }

    // 3. Continuous Floating Pulse & Soft Glow breathing
    val infiniteTransition = rememberInfiniteTransition(label = "splash_infinite")
    val floatingOffsetDp by infiniteTransition.animateFloat(
        initialValue = -7f,
        targetValue = 7f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floating_offset"
    )
    val glowPulse by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_pulse"
    )
    val dotPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1050, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "dot_phase"
    )

    // Sequenced entrance + random 2–4s loading + smooth exit
    LaunchedEffect(Unit) {
        // Step 1: Logo bounce + glow
        launch {
            logoAlpha.animateTo(1f, animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing))
        }
        launch {
            logoScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }
        launch {
            glowEntry.animateTo(1f, animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing))
        }

        // Step 2: Title & slogan slide up after logo starts settling
        launch {
            delay(280L)
            launch {
                titleAlpha.animateTo(1f, animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing))
            }
            launch {
                titleSlidePx.animateTo(0f, animationSpec = tween(durationMillis = 520, easing = FastOutSlowInEasing))
            }
            delay(140L)
            launch {
                subtitleAlpha.animateTo(1f, animationSpec = tween(durationMillis = 460, easing = FastOutSlowInEasing))
            }
            launch {
                subtitleSlidePx.animateTo(0f, animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing))
            }
        }

        // Step 4: Reveal loading bar and animate progress across the 2–4s random duration
        launch {
            delay(420L)
            loadingSectionAlpha.animateTo(1f, animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing))
        }
        launch {
            while (!isExiting) {
                delay(1150L)
                currentTipIndex = (currentTipIndex + 1) % shuffledTips.size
            }
        }

        loadingProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = splashDurationMillis.toInt(),
                easing = FastOutSlowInEasing
            )
        )

        // Wait cleanly if Firebase auth check is still finishing
        while (!latestIsAuthReady) {
            delay(60L)
        }

        // Step 5: Smooth crossfade & zoom-out exit
        isExiting = true
        launch {
            exitScale.animateTo(1.07f, animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing))
        }
        exitAlpha.animateTo(0f, animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing))
        latestOnExitComplete()
    }

    val backgroundBrush = if (isDarkTheme) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFF0A1428),
                Color(0xFF0F2142),
                Color(0xFF0B1C2E)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFFF2F7FF),
                Color(0xFFFFFFFF),
                Color(0xFFE9F5F4)
            )
        )
    }

    val glowPrimaryColor = if (isDarkTheme) BrandBlueLight else BrandBlue
    val glowSecondaryColor = if (isDarkTheme) BrandTealLight else BrandTeal
    val titleColor = if (isDarkTheme) Color(0xFFF0F6FF) else Color(0xFF0D2040)
    val subtitleColor = if (isDarkTheme) Color(0xFFA9C0DF) else Color(0xFF455D7D)
    val progressTrackColor = if (isDarkTheme) Color.White.copy(alpha = 0.14f) else BrandBlue.copy(alpha = 0.12f)
    val dotActiveColor = if (isDarkTheme) BrandBlueLight else BrandBlue

    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                alpha = exitAlpha.value
                scaleX = exitScale.value
                scaleY = exitScale.value
            }
            .background(backgroundBrush)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {}
            )
            .safeDrawingPadding()
            .testTag("splash_screen"),
        contentAlignment = Alignment.Center
    ) {
        // Subtle decorative background ambient circles
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        glowPrimaryColor.copy(alpha = if (isDarkTheme) 0.18f else 0.10f),
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.18f, size.height * 0.16f),
                    radius = size.minDimension * 0.65f
                ),
                center = Offset(size.width * 0.18f, size.height * 0.16f),
                radius = size.minDimension * 0.65f
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        glowSecondaryColor.copy(alpha = if (isDarkTheme) 0.14f else 0.09f),
                        Color.Transparent
                    ),
                    center = Offset(size.width * 0.86f, size.height * 0.84f),
                    radius = size.minDimension * 0.6f
                ),
                center = Offset(size.width * 0.86f, size.height * 0.84f),
                radius = size.minDimension * 0.6f
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 460.dp)
                .padding(horizontal = 32.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(Modifier.weight(1f))

            // Logo with soft radial glow + floating pulse + spring scale bounce
            Box(
                modifier = Modifier.size(210.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .size(210.dp)
                        .graphicsLayer {
                            val combinedScale = glowEntry.value * glowPulse
                            scaleX = combinedScale
                            scaleY = combinedScale
                            alpha = glowEntry.value
                        }
                ) {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                glowPrimaryColor.copy(alpha = if (isDarkTheme) 0.42f else 0.28f),
                                glowSecondaryColor.copy(alpha = if (isDarkTheme) 0.16f else 0.10f),
                                Color.Transparent
                            ),
                            center = center,
                            radius = size.minDimension / 2f
                        )
                    )
                }

                Box(
                    modifier = Modifier
                        .graphicsLayer {
                            scaleX = logoScale.value
                            scaleY = logoScale.value
                            alpha = logoAlpha.value
                            translationY = floatingOffsetDp.dp.toPx()
                        }
                        .shadow(
                            elevation = 20.dp,
                            shape = RoundedCornerShape(30.dp),
                            ambientColor = BrandBlue.copy(alpha = 0.35f),
                            spotColor = BrandBlue.copy(alpha = 0.42f)
                        )
                        .size(124.dp)
                        .clip(RoundedCornerShape(30.dp))
                        .testTag("splash_logo")
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_englearn_logo),
                        contentDescription = "Logo resmi English Grammar Learn",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            // Title & EngLearn brand badge (Fade-In & Slide Up)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.graphicsLayer {
                    alpha = titleAlpha.value
                    translationY = titleSlidePx.value
                }
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (isDarkTheme) BrandBlueLight.copy(alpha = 0.16f) else BrandBlue.copy(alpha = 0.10f)
                ) {
                    Text(
                        text = "EngLearn",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.1.sp
                        ),
                        color = if (isDarkTheme) BrandBlueLight else BrandBlue,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                    )
                }

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "English Grammar Learn",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = (-0.4).sp
                    ),
                    color = titleColor,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(8.dp))

            // Subtitle slogan (Fade-In & Slide Up)
            Text(
                text = "Learn English Step by Step",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.2.sp
                ),
                color = subtitleColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.graphicsLayer {
                    alpha = subtitleAlpha.value
                    translationY = subtitleSlidePx.value
                }
            )

            Spacer(Modifier.weight(1f))

            // Loading indicator: bouncing dots + smooth progress bar + rotating study tips
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(loadingSectionAlpha.value),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Bouncing 3 dots
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.height(18.dp)
                ) {
                    repeat(3) { index ->
                        val distance = ((dotPhase - index + 3f) % 3f).let { d ->
                            if (d < 1f) kotlin.math.sin(d * Math.PI).toFloat() else 0f
                        }
                        Box(
                            modifier = Modifier
                                .offset { IntOffset(0, (-6.dp.toPx() * distance).roundToInt()) }
                                .size((7f + 2f * distance).dp)
                                .clip(CircleShape)
                                .background(dotActiveColor.copy(alpha = 0.45f + 0.55f * distance))
                        )
                    }
                }

                // Animated gradient progress bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.76f)
                        .height(7.dp)
                        .clip(RoundedCornerShape(50))
                        .background(progressTrackColor)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(loadingProgress.value.coerceIn(0.03f, 1f))
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(50))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(BrandBlue, BrandTeal)
                                )
                            )
                    )
                }

                // Rotating random short grammar tips
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp),
                    contentAlignment = Alignment.Center
                ) {
                    AnimatedContent(
                        targetState = shuffledTips[currentTipIndex],
                        transitionSpec = {
                            (fadeIn(tween(320)) + slideInVertically(tween(320)) { it / 2 }) togetherWith
                                (fadeOut(tween(240)) + slideOutVertically(tween(240)) { -it / 2 })
                        },
                        label = "splash_tip"
                    ) { tip ->
                        Text(
                            text = tip,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Medium
                            ),
                            color = subtitleColor,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                    }
                }
            }
        }
    }
}
