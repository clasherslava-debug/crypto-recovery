package com.cryptorecovery.demo.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cryptorecovery.demo.R
import com.cryptorecovery.demo.data.DemoAppState
import com.cryptorecovery.demo.data.UserSettings
import com.cryptorecovery.demo.ui.components.GlowCard
import com.cryptorecovery.demo.ui.components.formatUsd
import com.cryptorecovery.demo.ui.theme.CaptionLavender
import com.cryptorecovery.demo.ui.theme.NeonViolet
import com.cryptorecovery.demo.ui.theme.NeonVioletSoft
import com.cryptorecovery.demo.ui.theme.SuccessGreen

@Composable
fun ProfileScreen(
    state: DemoAppState,
    onRedeemPromo: (String) -> Result<Double>,
    onUpdateSettings: ((UserSettings) -> UserSettings) -> Unit,
    onSignOut: () -> Unit,
    onResetDemo: () -> Unit
) {
    var activeDialog by remember { mutableStateOf<String?>(null) }
    var promoInput by remember { mutableStateOf("") }
    var statusText by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column {
            Text("Crypto Recovery", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Ваш профіль · DEMO", color = NeonVioletSoft, fontSize = 13.sp)
        }

        // Profile Hero
        GlowCard(glow = true, cornerRadius = 24.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.avatar_crypto_admin),
                        contentDescription = "Crypto Admin Avatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .border(2.5.dp, NeonViolet, CircleShape)
                    )
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(state.settings.displayName, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.Default.Verified, contentDescription = null, tint = NeonVioletSoft, modifier = Modifier.size(18.dp))
                        }
                        Text("ID: CR-0001", color = CaptionLavender, fontSize = 13.sp)
                        Text("Головний куратор · DEMO", color = NeonVioletSoft, fontSize = 12.sp)
                    }
                }
                Row(modifier = Modifier.fillMaxWidth()) {
                    ProfileStat(Modifier.weight(1f), "${state.profileChecksCount}", "Перевірок")
                    ProfileStat(Modifier.weight(1f), formatUsd(state.balanceUsd, state.settings.hideBalances), "DEMO дохід")
                    ProfileStat(Modifier.weight(1f), "${state.profileCommissionPct}%", "Комісія")
                }
            }
        }

        ProfileMenuRow(Icons.Default.Settings, "Налаштування акаунта") { activeDialog = "account" }
        ProfileMenuRow(Icons.Default.Security, "Безпека") { activeDialog = "security" }
        ProfileMenuRow(Icons.Default.Notifications, "Сповіщення") { activeDialog = "notifications" }
        ProfileMenuRow(Icons.Default.CardGiftcard, "Бонуси та промокоди") { activeDialog = "promos" }
        ProfileMenuRow(Icons.Default.Info, "Про додаток") { activeDialog = "about" }
        ProfileMenuRow(Icons.Default.Logout, "Вийти з акаунта") { onSignOut() }

        if (statusText != null) {
            Text(statusText ?: "", color = SuccessGreen, fontSize = 12.sp)
        }
        Spacer(Modifier.height(12.dp))
    }

    when (activeDialog) {
        "security" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("Безпека (DEMO)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        "Додаток не запитує seed-фрази, приватні ключі чи паролі.",
                        color = SuccessGreen,
                        fontSize = 12.sp
                    )
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Приховувати баланси")
                        Switch(
                            checked = state.settings.hideBalances,
                            onCheckedChange = { checked -> onUpdateSettings { it.copy(hideBalances = checked) } }
                        )
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Біометричний захист")
                        Switch(
                            checked = state.settings.biometricLock,
                            onCheckedChange = { checked -> onUpdateSettings { it.copy(biometricLock = checked) } }
                        )
                    }
                }
            },
            confirmButton = { TextButton(onClick = { activeDialog = null }) { Text("Готово") } }
        )

        "promos" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("Промокоди · DEMO") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Коди: DEMO100, WELCOME50, BONUS250", fontSize = 12.sp, color = CaptionLavender)
                    OutlinedTextField(
                        value = promoInput,
                        onValueChange = { promoInput = it },
                        label = { Text("Промокод") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onRedeemPromo(promoInput).onSuccess { bonus ->
                        statusText = "Нараховано +${formatUsd(bonus)} DEMO!"
                        promoInput = ""
                        activeDialog = null
                    }.onFailure { err ->
                        statusText = err.message
                    }
                }) { Text("Активувати") }
            },
            dismissButton = { TextButton(onClick = { activeDialog = null }) { Text("Закрити") } }
        )

        "about" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("Crypto Recovery v1.0.0-demo") },
            text = {
                Text("Нативний Kotlin + Jetpack Compose додаток. Усі операції та баланси є демонстраційними (DEMO).")
            },
            confirmButton = { TextButton(onClick = { activeDialog = null }) { Text("Зрозуміло") } }
        )

        "account" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("Налаштування акаунта") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("API URL: ${state.settings.apiBaseUrl}", fontSize = 12.sp, color = CaptionLavender)
                    TextButton(onClick = {
                        onResetDemo()
                        activeDialog = null
                        statusText = "DEMO-дані скинуто."
                    }) { Text("Скинути DEMO-дані") }
                }
            },
            confirmButton = { TextButton(onClick = { activeDialog = null }) { Text("Закрити") } }
        )

        "notifications" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("Сповіщення") },
            text = {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Нові завдання")
                    Switch(
                        checked = state.settings.notifyTasks,
                        onCheckedChange = { checked -> onUpdateSettings { it.copy(notifyTasks = checked) } }
                    )
                }
            },
            confirmButton = { TextButton(onClick = { activeDialog = null }) { Text("Готово") } }
        )
    }
}

@Composable
private fun ProfileStat(modifier: Modifier, value: String, label: String) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold, maxLines = 1)
        Text(label, color = CaptionLavender, fontSize = 11.sp, maxLines = 1)
    }
}

@Composable
private fun ProfileMenuRow(icon: ImageVector, label: String, onClick: () -> Unit) {
    GlowCard(
        cornerRadius = 16.dp,
        padding = 14.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = NeonVioletSoft, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(12.dp))
            Text(label, color = Color.White, fontSize = 14.sp, modifier = Modifier.weight(1f))
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = CaptionLavender)
        }
    }
}
