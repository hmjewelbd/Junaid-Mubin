package com.example.ui.screens.games

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.age.AgeRoutineEngine
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.navigation.RetroGame
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.LocalKidsThemeExtras
import kotlin.random.Random

@Composable
fun ParentsGamesHubScreen(
    hasPassword: Boolean,
    highScores: Map<String, Int>,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onVerifyPassword: (String) -> Boolean,
    onSetPassword: (String) -> Unit,
    onSelectGame: (RetroGame) -> Unit,
    onBack: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val extras = LocalKidsThemeExtras.current

    var passwordConfigured by remember(hasPassword) { mutableStateOf(hasPassword) }
    var unlocked by remember { mutableStateOf(false) }

    var passwordInput by remember { mutableStateOf("") }
    var confirmInput by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    var showChangePasswordDialog by remember { mutableStateOf(false) }
    var showForgotDialog by remember { mutableStateOf(false) }

    if (showChangePasswordDialog) {
        var newPass by remember { mutableStateOf("") }
        var newConfirm by remember { mutableStateOf("") }
        var dlgError by remember { mutableStateOf<String?>(null) }

        AlertDialog(
            onDismissRequest = { showChangePasswordDialog = false },
            icon = { Icon(Icons.Rounded.Key, contentDescription = null, tint = cs.primary) },
            title = { Text("নতুন পাসওয়ার্ড সেট করুন") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = newPass,
                        onValueChange = { newPass = it; dlgError = null },
                        label = { Text("নতুন পাসওয়ার্ড (কমপক্ষে ৪ অক্ষর)") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation()
                    )
                    OutlinedTextField(
                        value = newConfirm,
                        onValueChange = { newConfirm = it; dlgError = null },
                        label = { Text("পাসওয়ার্ড আবার লিখুন") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        isError = dlgError != null,
                        supportingText = dlgError?.let { msg -> { Text(msg) } }
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        when {
                            newPass.trim().length < 4 -> dlgError = "কমপক্ষে ৪টি অক্ষর বা সংখ্যা দিন"
                            newPass.trim() != newConfirm.trim() -> dlgError = "দুটি পাসওয়ার্ড মেলেনি"
                            else -> {
                                onSetPassword(newPass.trim())
                                passwordConfigured = true
                                showChangePasswordDialog = false
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = cs.primary, contentColor = cs.onPrimary)
                ) {
                    Text("সংরক্ষণ করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { showChangePasswordDialog = false }) { Text("বাতিল") }
            }
        )
    }

    if (showForgotDialog) {
        val a = remember { Random.nextInt(12, 26) }
        val b = remember { Random.nextInt(11, 24) }
        var ans by remember { mutableStateOf("") }
        var resetErr by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            title = { Text("অভিভাবক রিকভারি") },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "নতুন পাসওয়ার্ড সেট করতে ছোট্ট অঙ্কটি সমাধান করুন:",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        "$a + $b = ?",
                        style = MaterialTheme.typography.headlineMedium,
                        color = cs.primary,
                        fontWeight = FontWeight.ExtraBold
                    )
                    OutlinedTextField(
                        value = ans,
                        onValueChange = { ans = it.filter { ch -> ch.isDigit() }; resetErr = false },
                        label = { Text("উত্তর লিখুন") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        isError = resetErr,
                        supportingText = if (resetErr) {
                            { Text("সঠিক উত্তরটি দিন") }
                        } else null
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (ans.trim().toIntOrNull() == a + b) {
                            showForgotDialog = false
                            showChangePasswordDialog = true
                        } else {
                            resetErr = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = cs.primary, contentColor = cs.onPrimary)
                ) {
                    Text("যাচাই করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { showForgotDialog = false }) { Text("বাতিল") }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "অভিভাবক গেম কর্নার",
            subtitleEn = if (unlocked) "5 Unlimited Offline Retro Games" else "Password Protected Zone",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = cs.primary
        )

        if (!unlocked) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(30.dp),
                    color = cs.surface,
                    contentColor = cs.onSurface,
                    border = BorderStroke(2.dp, cs.primary.copy(alpha = 0.4f)),
                    shadowElevation = 6.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = cs.primaryContainer,
                            modifier = Modifier.size(68.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Lock,
                                    contentDescription = "পাসওয়ার্ড লক",
                                    tint = cs.onPrimaryContainer,
                                    modifier = Modifier.size(34.dp)
                                )
                            }
                        }

                        Text(
                            text = if (passwordConfigured) "পাসওয়ার্ড দিয়ে আনলক করুন" else "গেম কর্নারের পাসওয়ার্ড তৈরি করুন",
                            fontFamily = BalooDa2FontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = cs.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = if (passwordConfigured) {
                                "৫টি আনলিমিটেড অফলাইন গেম খুলতে অভিভাবকের পাসওয়ার্ড লিখুন।"
                            } else {
                                "প্রথমবার প্রবেশ করছেন! যেন বাচ্চা নিজে নিজে খুলতে না পারে তাই কমপক্ষে ৪ অক্ষরের একটি পাসওয়ার্ড সেট করুন।"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = cs.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        OutlinedTextField(
                            value = passwordInput,
                            onValueChange = { passwordInput = it; errorMessage = null },
                            label = { Text("পাসওয়ার্ড লিখুন") },
                            singleLine = true,
                            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                            trailingIcon = {
                                IconButton(onClick = { showPassword = !showPassword }) {
                                    Icon(
                                        imageVector = if (showPassword) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                        contentDescription = if (showPassword) "লুকান" else "দেখুন"
                                    )
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("games_password_input")
                        )

                        if (!passwordConfigured) {
                            OutlinedTextField(
                                value = confirmInput,
                                onValueChange = { confirmInput = it; errorMessage = null },
                                label = { Text("পাসওয়ার্ড আবার লিখুন") },
                                singleLine = true,
                                visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("games_password_confirm_input")
                            )
                        }

                        if (errorMessage != null) {
                            Text(
                                text = errorMessage.orEmpty(),
                                style = MaterialTheme.typography.bodySmall,
                                color = cs.error,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        BounceSurface(
                            onClick = {
                                val trimmed = passwordInput.trim()
                                if (!passwordConfigured) {
                                    when {
                                        trimmed.length < 4 -> errorMessage = "কমপক্ষে ৪টি অক্ষর বা সংখ্যা দিন।"
                                        trimmed != confirmInput.trim() -> errorMessage = "দুটি পাসওয়ার্ড এক হয়নি।"
                                        else -> {
                                            onSetPassword(trimmed)
                                            passwordConfigured = true
                                            unlocked = true
                                        }
                                    }
                                } else {
                                    if (onVerifyPassword(trimmed)) {
                                        unlocked = true
                                    } else {
                                        errorMessage = "ভুল পাসওয়ার্ড! আবার চেষ্টা করুন।"
                                    }
                                }
                            },
                            color = cs.primary,
                            contentColor = cs.onPrimary,
                            shape = RoundedCornerShape(50.dp),
                            testTag = "games_unlock_button",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Rounded.LockOpen, contentDescription = null, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (passwordConfigured) "গেম কর্নার খুলুন" else "পাসওয়ার্ড সেট করে খুলুন",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                        }

                        if (passwordConfigured) {
                            TextButton(onClick = { showForgotDialog = true }) {
                                Text("পাসওয়ার্ড ভুলে গেছেন?", color = cs.primary, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }
        } else {
            val gamePalette = listOf(
                Color(0xFF0284C7) to (if (extras.isDark) Color(0xFF0E3A58) else Color(0xFFE0F2FE)),
                Color(0xFF059669) to (if (extras.isDark) Color(0xFF0D3E2E) else Color(0xFFD1FAE5)),
                Color(0xFFD97706) to (if (extras.isDark) Color(0xFF4A370C) else Color(0xFFFFF3CC)),
                Color(0xFF7C3AED) to (if (extras.isDark) Color(0xFF332056) else Color(0xFFEDE9FE)),
                Color(0xFFEA580C) to (if (extras.isDark) Color(0xFF4F240D) else Color(0xFFFFEDD5))
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = cs.primaryContainer,
                        contentColor = cs.onPrimaryContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "৫টি আনলিমিটেড অফলাইন গেম 🎮",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = cs.onPrimaryContainer
                                )
                                Text(
                                    text = "ইন্টারনেট ছাড়াই খেলুন, হাই-স্কোর সেভ থাকবে!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = cs.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            TextButton(
                                onClick = { showChangePasswordDialog = true },
                                modifier = Modifier.testTag("change_games_password_button")
                            ) {
                                Icon(Icons.Rounded.Key, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("পাসওয়ার্ড", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                items(RetroGame.entries, key = { it.id }) { game ->
                    val best = highScores[game.id] ?: 0
                    val (accent, softBg) = gamePalette[game.ordinal % gamePalette.size]
                    val textAccent = if (extras.isDark) {
                        Color(
                            red = (accent.red + 0.35f).coerceAtMost(1f),
                            green = (accent.green + 0.35f).coerceAtMost(1f),
                            blue = (accent.blue + 0.35f).coerceAtMost(1f)
                        )
                    } else accent

                    BounceSurface(
                        onClick = { onSelectGame(game) },
                        color = softBg,
                        contentColor = cs.onSurface,
                        border = BorderStroke(2.dp, textAccent.copy(alpha = 0.4f)),
                        shape = RoundedCornerShape(26.dp),
                        shadowElevation = 4.dp,
                        testTag = "game_card_${game.id}"
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = cs.surface,
                                shadowElevation = 3.dp,
                                modifier = Modifier.size(64.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(text = game.emoji, fontSize = 32.sp)
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = "${game.titleBn} (${game.titleEn})",
                                    fontFamily = BalooDa2FontFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 19.sp,
                                    color = textAccent
                                )
                                Text(
                                    text = game.subtitleBn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = cs.onSurface
                                )
                                Surface(
                                    shape = RoundedCornerShape(50.dp),
                                    color = cs.surface
                                ) {
                                    Text(
                                        text = "সর্বোচ্চ স্কোর: ${AgeRoutineEngine.toBanglaDigits(best)}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = textAccent,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "খেলুন",
                                tint = textAccent
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
