package com.cryptorecovery.demo.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cryptorecovery.demo.data.DemoAppState
import com.cryptorecovery.demo.data.defaultExchanges
import com.cryptorecovery.demo.ui.components.GlowCard
import com.cryptorecovery.demo.ui.components.NeonAreaChart
import com.cryptorecovery.demo.ui.components.PrimaryNeonButton
import com.cryptorecovery.demo.ui.components.formatUsd
import com.cryptorecovery.demo.ui.theme.CaptionLavender
import com.cryptorecovery.demo.ui.theme.GoldAccent
import com.cryptorecovery.demo.ui.theme.NeonViolet
import com.cryptorecovery.demo.ui.theme.NeonVioletSoft
import com.cryptorecovery.demo.ui.theme.SuccessGreen

@Composable
fun HomeScreen(
    state: DemoAppState,
    onWithdraw: (Double, String) -> Result<String>,
    onAdvanceTask: () -> Unit,
    onOpenHistory: () -> Unit,
    onOpenProfile: () -> Unit
) {
    var showWithdrawDialog by remember { mutableStateOf(false) }
    var withdrawAmount by remember { mutableStateOf("250") }
    var withdrawLabel by remember { mutableStateOf("TQz7...DEMO") }
    var feedback by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column {
            Text("Crypto Recovery", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Знайди. Перевір. Зароби. · DEMO", color = CaptionLavender, fontSize = 13.sp)
        }

        // Balance Card
        GlowCard(glow = true, cornerRadius = 24.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Ваш баланс (DEMO)", color = CaptionLavender, fontSize = 13.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = formatUsd(state.balanceUsd, state.settings.hideBalances),
                            color = Color.White,
                            fontSize = 31.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "↗ +${state.todayGrowthPct}% за сьогодні",
                            color = SuccessGreen,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    NeonAreaChart(
                        points = listOf(11f, 12f, 14f, 16f, 15f, 18f, 21f, 24f),
                        modifier = Modifier
                            .width(126.dp)
                            .height(78.dp)
                    )
                }
                PrimaryNeonButton(text = "Вивести кошти (DEMO)") {
                    feedback = null
                    showWithdrawDialog = true
                }
            }
        }

        // Quick Actions
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            QuickActionTile(Modifier.weight(1f), Icons.Default.Checklist, "Завдання") { onAdvanceTask() }
            QuickActionTile(Modifier.weight(1f), Icons.Default.BarChart, "Статистика") { onOpenHistory() }
            QuickActionTile(Modifier.weight(1f), Icons.Default.CardGiftcard, "Нагороди") { onOpenProfile() }
            QuickActionTile(Modifier.weight(1f), Icons.Default.Settings, "Налашт.") { onOpenProfile() }
        }

        // Exchanges
        GlowCard(cornerRadius = 22.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Доступні біржі", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Text("Всього: ${defaultExchanges.size}", color = NeonVioletSoft, fontSize = 13.sp)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    defaultExchanges.forEach { ex ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0xFF130D21))
                                .border(1.dp, NeonViolet.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
                                .padding(vertical = 10.dp, horizontal = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = ex.name,
                                color = Color(0xFFE6E0F5),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }

        // Current Task
        GlowCard(
            cornerRadius = 22.dp,
            modifier = Modifier.clickable { onAdvanceTask() }
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Поточне завдання", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Text(
                        text = if (state.currentTask.completed) "Виконано" else "Активно",
                        color = SuccessGreen,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFF1F123A)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Bolt, contentDescription = null, tint = NeonVioletSoft)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(state.currentTask.title, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        Text(
                            "Залишилось: ${state.currentTask.remainingTime} · DEMO",
                            color = CaptionLavender,
                            fontSize = 12.sp
                        )
                    }
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = CaptionLavender)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LinearProgressIndicator(
                        progress = { state.currentTask.progress / 100f },
                        modifier = Modifier
                            .weight(1f)
                            .height(8.dp)
                            .clip(RoundedCornerShape(99.dp)),
                        color = NeonViolet,
                        trackColor = Color(0xFF1C142F)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text("${state.currentTask.progress}%", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Stats
        GlowCard(cornerRadius = 22.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Ваша статистика · DEMO", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                }
                Row(modifier = Modifier.fillMaxWidth()) {
                    StatColumn(Modifier.weight(1f), "Перевірок", "${state.homeChecksCount}")
                    StatColumn(
                        Modifier.weight(1f),
                        "Дохід (DEMO)",
                        formatUsd(state.totalIncomeUsd, state.settings.hideBalances)
                    )
                    StatColumn(Modifier.weight(1f), "Комісія", "${state.homeCommissionPct}%")
                }
            }
        }

        if (feedback != null) {
            Text(feedback ?: "", color = SuccessGreen, fontSize = 12.sp)
        }
        Spacer(Modifier.height(12.dp))
    }

    if (showWithdrawDialog) {
        AlertDialog(
            onDismissRequest = { showWithdrawDialog = false },
            title = { Text("DEMO-заявка на виведення") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        "Реальні виплати не виконуються. Операція зберігається локально з міткою DEMO.",
                        fontSize = 12.sp,
                        color = CaptionLavender
                    )
                    OutlinedTextField(
                        value = withdrawAmount,
                        onValueChange = { withdrawAmount = it },
                        label = { Text("Сума (USD DEMO)") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = withdrawLabel,
                        onValueChange = { withdrawLabel = it },
                        label = { Text("Мітка гаманця (без ключів)") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val amount = withdrawAmount.replace(',', '.').toDoubleOrNull() ?: 0.0
                    val result = onWithdraw(amount, withdrawLabel)
                    result.onSuccess { ref ->
                        feedback = "Створено DEMO-заявку $ref"
                        showWithdrawDialog = false
                    }.onFailure { err ->
                        feedback = err.message
                    }
                }) { Text("Підтвердити") }
            },
            dismissButton = {
                TextButton(onClick = { showWithdrawDialog = false }) { Text("Скасувати") }
            }
        )
    }
}

@Composable
private fun QuickActionTile(
    modifier: Modifier,
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    GlowCard(
        modifier = modifier
            .height(82.dp)
            .clickable(onClick = onClick),
        cornerRadius = 18.dp,
        padding = 8.dp
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = NeonVioletSoft, modifier = Modifier.size(22.dp))
            Spacer(Modifier.height(6.dp))
            Text(label, color = Color(0xFFEDE7FA), fontSize = 11.sp, maxLines = 1)
        }
    }
}

@Composable
private fun StatColumn(modifier: Modifier, label: String, value: String) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, color = CaptionLavender, fontSize = 11.sp, maxLines = 1)
        Spacer(Modifier.height(4.dp))
        Text(value, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold, maxLines = 1)
    }
}
