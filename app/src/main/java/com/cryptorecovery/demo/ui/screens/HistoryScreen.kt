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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cryptorecovery.demo.data.DemoAppState
import com.cryptorecovery.demo.data.TransactionCategory
import com.cryptorecovery.demo.data.TransactionItem
import com.cryptorecovery.demo.ui.components.GlowCard
import com.cryptorecovery.demo.ui.components.NeonAreaChart
import com.cryptorecovery.demo.ui.components.formatUsd
import com.cryptorecovery.demo.ui.theme.CaptionLavender
import com.cryptorecovery.demo.ui.theme.DangerRose
import com.cryptorecovery.demo.ui.theme.NeonViolet
import com.cryptorecovery.demo.ui.theme.NeonVioletSoft
import com.cryptorecovery.demo.ui.theme.SuccessGreen

@Composable
fun HistoryScreen(state: DemoAppState) {
    var selectedFilter by remember { mutableStateOf<TransactionCategory?>(null) }
    var selectedTx by remember { mutableStateOf<TransactionItem?>(null) }

    val filtered = remember(state.transactions, selectedFilter) {
        if (selectedFilter == null) state.transactions
        else state.transactions.filter { it.category == selectedFilter }
    }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column {
            Text("Crypto Recovery", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Історія операцій · DEMO", color = NeonVioletSoft, fontSize = 13.sp)
        }

        // Filter row
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            FilterChipBtn(Modifier.weight(1f), "Усі", selectedFilter == null) { selectedFilter = null }
            FilterChipBtn(Modifier.weight(1f), "Завдання", selectedFilter == TransactionCategory.TASK) {
                selectedFilter = TransactionCategory.TASK
            }
            FilterChipBtn(Modifier.weight(1f), "Виплати", selectedFilter == TransactionCategory.PAYOUT) {
                selectedFilter = TransactionCategory.PAYOUT
            }
            FilterChipBtn(Modifier.weight(1f), "Бонуси", selectedFilter == TransactionCategory.BONUS) {
                selectedFilter = TransactionCategory.BONUS
            }
        }

        // 30-day stats + chart
        GlowCard(glow = true, cornerRadius = 24.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Статистика за 30 днів · DEMO", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Row(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Перевірок", color = CaptionLavender, fontSize = 11.sp)
                        Text("42", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("↑ +12%", color = SuccessGreen, fontSize = 11.sp)
                    }
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Дохід", color = CaptionLavender, fontSize = 11.sp)
                        Text(
                            formatUsd(state.totalIncomeUsd, state.settings.hideBalances),
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text("↑ +18%", color = SuccessGreen, fontSize = 11.sp)
                    }
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Комісія", color = CaptionLavender, fontSize = 11.sp)
                        Text("25%", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("DEMO", color = NeonVioletSoft, fontSize = 11.sp)
                    }
                }
                NeonAreaChart(
                    points = listOf(6.4f, 6.1f, 9.1f, 11.6f, 9.8f, 7.9f, 11.4f, 10.2f, 13.8f, 16.1f, 14.6f, 18.7f),
                    showNodes = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                )
            }
        }

        Text("Останні операції", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)

        filtered.forEach { tx ->
            GlowCard(
                cornerRadius = 18.dp,
                padding = 12.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { selectedTx = tx }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val iconBg = when (tx.category) {
                        TransactionCategory.BONUS -> Color(0xFF2A1554)
                        TransactionCategory.PAYOUT -> Color(0xFF3A1020)
                        TransactionCategory.TASK -> Color(0xFF0E3622)
                    }
                    val iconTint = when (tx.category) {
                        TransactionCategory.BONUS -> NeonVioletSoft
                        TransactionCategory.PAYOUT -> DangerRose
                        TransactionCategory.TASK -> SuccessGreen
                    }
                    val iconVec = when (tx.category) {
                        TransactionCategory.BONUS -> Icons.Default.CardGiftcard
                        TransactionCategory.PAYOUT -> Icons.Default.ArrowUpward
                        TransactionCategory.TASK -> Icons.Default.Check
                    }
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(iconBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(iconVec, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(tx.title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                        Text(tx.subtitle, color = CaptionLavender, fontSize = 12.sp, maxLines = 1)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        val sign = if (tx.isPositive) "+ " else "- "
                        Text(
                            text = if (state.settings.hideBalances) "••••" else "$sign${formatUsd(tx.amountUsd)}",
                            color = if (tx.isPositive) SuccessGreen else DangerRose,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(tx.dateLabel, color = CaptionLavender, fontSize = 11.sp)
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
    }

    selectedTx?.let { tx ->
        AlertDialog(
            onDismissRequest = { selectedTx = null },
            title = { Text(tx.title) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Сума: ${if (tx.isPositive) "+" else "-"}${formatUsd(tx.amountUsd)} (DEMO)")
                    Text("Статус: ${tx.status}")
                    Text("Дата: ${tx.dateLabel}")
                    Text("Код: ${tx.referenceCode}")
                    tx.foundUsd?.let { Text("Запис (DEMO): ${formatUsd(it)}") }
                    tx.commissionPct?.let { Text("Комісія: $it%") }
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedTx = null }) { Text("Закрити") }
            }
        )
    }
}

@Composable
private fun FilterChipBtn(modifier: Modifier, label: String, active: Boolean, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .height(38.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (active) NeonViolet else Color(0xFF110C1D))
            .border(1.dp, NeonViolet.copy(alpha = if (active) 0.7f else 0.25f), RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(label, color = if (active) Color.White else CaptionLavender, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
    }
}
