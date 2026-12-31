package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudSync
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import com.example.R
import com.example.data.firebase.onGoogleSignInClicked
import com.example.domain.model.AppearanceSettings
import com.example.domain.model.AvatarPreset
import com.example.domain.model.SoundAnimationSettings
import com.example.domain.model.UserProfileData
import com.example.ui.audio.LocalFeedbackController
import com.example.ui.components.SoundAnimationSettingsCard
import com.example.ui.components.UserAvatar
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandTeal
import com.example.ui.theme.SuccessGreen
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProfileSettingsScreen(
    profile: UserProfileData,
    appearance: AppearanceSettings,
    soundAnimation: SoundAnimationSettings,
    isDarkTheme: Boolean,
    isSyncing: Boolean,
    masteredUnitsCount: Int,
    totalAttempts: Int,
    vocabCount: Int,
    onUpdateProfile: (displayName: String, username: String, email: String, avatarPresetId: String) -> Unit,
    onPickPhoto: (android.net.Uri) -> Unit,
    onToggleDarkMode: () -> Unit,
    onOpenBackgroundSheet: () -> Unit,
    onToggleUiClickSound: (Boolean) -> Unit,
    onToggleQuizRewardSound: (Boolean) -> Unit,
    onToggleVisualAnimations: (Boolean) -> Unit,
    onToggleHapticFeedback: (Boolean) -> Unit,
    onSyncNow: () -> Unit,
    onLinkGoogleSuccess: () -> Unit,
    onSignOut: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val feedback = LocalFeedbackController.current

    var nameInput by remember(profile.displayName) { mutableStateOf(profile.displayName) }
    var usernameInput by remember(profile.username) { mutableStateOf(profile.username) }
    var emailInput by remember(profile.email) { mutableStateOf(profile.email) }
    var selectedAvatarId by remember(profile.avatarPresetId) { mutableStateOf(profile.avatarPresetId) }
    var isLinkingGoogle by remember { mutableStateOf(false) }

    val avatarPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) onPickPhoto(uri)
    }

    val lastSyncLabel = remember(profile.lastSyncedMillis) {
        if (profile.lastSyncedMillis <= 0L) {
            "Belum pernah disinkronkan"
        } else {
            val fmt = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.forLanguageTag("id-ID"))
            "Terakhir: ${fmt.format(Date(profile.lastSyncedMillis))}"
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text("Profil & Pengaturan", style = MaterialTheme.typography.headlineLarge)
            }

            // Profile Header Card with Avatar Upload & Stats
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        UserAvatar(
                            photoUriOrUrl = profile.photoUriOrUrl,
                            avatarPresetId = selectedAvatarId,
                            size = 86.dp
                        )

                        OutlinedButton(
                            onClick = {
                                feedback.click()
                                avatarPicker.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                            modifier = Modifier.testTag("upload_avatar_button")
                        ) {
                            Icon(Icons.Rounded.AddPhotoAlternate, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Unggah Foto Profil")
                        }

                        // Curated Avatar Presets
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
                        ) {
                            AvatarPreset.entries.forEach { preset ->
                                val chosen = selectedAvatarId == preset.id
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(Color(preset.colorHex).copy(alpha = 0.22f))
                                        .border(
                                            width = if (chosen) 2.5.dp else 1.dp,
                                            color = if (chosen) Color(preset.colorHex) else Color.Transparent,
                                            shape = CircleShape
                                        )
                                        .clickable {
                                            feedback.select()
                                            selectedAvatarId = preset.id
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(preset.emojiSymbol, fontSize = 22.sp)
                                    if (chosen) {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.BottomEnd)
                                                .size(16.dp)
                                                .clip(CircleShape)
                                                .background(Color(preset.colorHex)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(Icons.Rounded.Check, null, tint = Color.White, modifier = Modifier.size(10.dp))
                                        }
                                    }
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            ProfileStat("Unit", "$masteredUnitsCount", SuccessGreen)
                            ProfileStat("Kuis", "$totalAttempts", BrandBlue)
                            ProfileStat("Vocab", "$vocabCount", BrandTeal)
                        }
                    }
                }
            }

            // Edit Account Details Card
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("Detail Akun", style = MaterialTheme.typography.titleMedium)

                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = { nameInput = it },
                            label = { Text("Nama Lengkap") },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().testTag("profile_name_input")
                        )

                        OutlinedTextField(
                            value = usernameInput,
                            onValueChange = { usernameInput = it },
                            label = { Text("Username") },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().testTag("profile_username_input")
                        )

                        OutlinedTextField(
                            value = emailInput,
                            onValueChange = { if (profile.isGuest) emailInput = it },
                            label = { Text("Alamat Gmail / Email") },
                            readOnly = !profile.isGuest,
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            supportingText = {
                                Text(
                                    if (profile.isGuest) "Label opsional untuk Mode Tamu."
                                    else "Dikelola otomatis oleh Akun Google Anda."
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Button(
                            onClick = {
                                feedback.click()
                                onUpdateProfile(nameInput, usernameInput, emailInput, selectedAvatarId)
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("save_profile_button")
                        ) {
                            Text("Simpan Perubahan Profil")
                        }
                    }
                }
            }

            // Security / Password Guidance Card
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.Security, null, tint = MaterialTheme.colorScheme.primary)
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Keamanan & Sandi Akun", style = MaterialTheme.typography.titleSmall)
                            Text(
                                text = if (profile.isGuest) {
                                    "Anda sedang menggunakan Mode Tamu lokal. Tautkan Akun Google untuk keamanan sandi & pencadangan cloud otomatis."
                                } else {
                                    "Login Anda diamankan oleh Google Sign-In. Untuk mengganti password atau verifikasi 2 langkah, buka Pengaturan Akun Google (myaccount.google.com)."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Cloud Sync / Link Account Card
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (profile.isGuest) {
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                        } else {
                            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                        }
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = if (profile.isGuest) Icons.Rounded.CloudSync else Icons.Rounded.CloudDone,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column {
                                Text(
                                    text = if (profile.isGuest) "Tautkan Akun Google" else "Sinkronisasi Cloud Aktif",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = if (profile.isGuest) {
                                        "Simpan progres, Vocabulary Bank & riwayat lintas perangkat."
                                    } else {
                                        lastSyncLabel
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        if (profile.isGuest) {
                            Button(
                                onClick = {
                                    feedback.click()
                                    isLinkingGoogle = true
                                    onGoogleSignInClicked(
                                        context = context,
                                        credentialManager = credentialManager,
                                        scope = scope,
                                        onAuthSuccess = {
                                            isLinkingGoogle = false
                                            onLinkGoogleSuccess()
                                        },
                                        onAuthError = { msg ->
                                            isLinkingGoogle = false
                                            onShowMessage(msg)
                                        },
                                        onAuthCancelled = { isLinkingGoogle = false }
                                    )
                                },
                                enabled = !isLinkingGoogle,
                                modifier = Modifier.fillMaxWidth().testTag("link_google_account_button")
                            ) {
                                if (isLinkingGoogle) {
                                    CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                                    Spacer(Modifier.width(8.dp))
                                }
                                Text("Tautkan & Sinkronkan dengan Google")
                            }
                        } else {
                            OutlinedButton(
                                onClick = {
                                    feedback.click()
                                    onSyncNow()
                                },
                                enabled = !isSyncing,
                                modifier = Modifier.fillMaxWidth().testTag("sync_now_button")
                            ) {
                                if (isSyncing) {
                                    CircularProgressIndicator(Modifier.size(16.dp), strokeWidth = 2.dp)
                                    Spacer(Modifier.width(8.dp))
                                }
                                Text("Sinkronkan Data Sekarang")
                            }
                        }
                    }
                }
            }

            // Theme & Background Card
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Tampilan Aplikasi", style = MaterialTheme.typography.titleMedium)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Icon(Icons.Rounded.DarkMode, null, tint = MaterialTheme.colorScheme.primary)
                                Text("Mode Gelap (Dark Mode)", style = MaterialTheme.typography.bodyLarge)
                            }
                            Switch(
                                checked = isDarkTheme,
                                onCheckedChange = { checked ->
                                    feedback.toggle(checked)
                                    onToggleDarkMode()
                                },
                                modifier = Modifier.testTag("profile_dark_mode_switch")
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                feedback.click()
                                onOpenBackgroundSheet()
                            },
                            modifier = Modifier.fillMaxWidth().testTag("profile_background_button")
                        ) {
                            Icon(Icons.Rounded.Palette, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Ganti Background (${appearance.backgroundPreset.label})")
                        }
                    }
                }
            }

            // Sound & Animation Settings Card
            item {
                SoundAnimationSettingsCard(
                    settings = soundAnimation,
                    onToggleUiClick = onToggleUiClickSound,
                    onToggleQuizReward = onToggleQuizRewardSound,
                    onToggleVisualAnimations = onToggleVisualAnimations,
                    onToggleHaptics = onToggleHapticFeedback
                )
            }

            // About App Card with Official Logo
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth().testTag("about_app_card")
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Tentang Aplikasi", style = MaterialTheme.typography.titleMedium)

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_englearn_logo),
                                contentDescription = "Logo resmi English Grammar Learn",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(58.dp)
                                    .clip(RoundedCornerShape(15.dp))
                                    .testTag("about_app_logo")
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = "English Grammar Learn (EngLearn)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Learn English Step by Step",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                                ) {
                                    Text(
                                        text = "Versi 1.0 • 130 Unit • 7.444 Soal",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }

                        Text(
                            text = "Aplikasi belajar grammar bahasa Inggris terstruktur dengan ringkasan materi, bank soal interaktif empat mode, Tap-to-Translate, Vocabulary Bank, sistem Hearts, dan Streak harian.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Logout button
            item {
                OutlinedButton(
                    onClick = {
                        feedback.click()
                        onSignOut()
                    },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth().height(50.dp).testTag("logout_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Logout, null, Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(if (profile.isGuest) "Keluar dari Mode Tamu" else "Logout Akun Google")
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun ProfileStat(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge, color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
