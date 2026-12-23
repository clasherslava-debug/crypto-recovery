package com.cryptorecovery.demo.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cryptorecovery.demo.data.DemoAppState
import com.cryptorecovery.demo.ui.components.GlowCard
import com.cryptorecovery.demo.ui.components.PrimaryNeonButton
import com.cryptorecovery.demo.ui.theme.CaptionLavender
import com.cryptorecovery.demo.ui.theme.NeonVioletSoft
import com.cryptorecovery.demo.ui.theme.SuccessGreen

@Composable
fun SupportScreen(
    state: DemoAppState,
    onCreateTicket: (String, String) -> Result<Unit>
) {
    val context = LocalContext.current
    var showCreateDialog by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column {
            Text("Crypto Recovery", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Служба підтримки · DEMO", color = NeonVioletSoft, fontSize = 13.sp)
        }

        // Telegram Card
        GlowCard(glow = true, cornerRadius = 24.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF1F1140)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Send, contentDescription = null, tint = NeonVioletSoft, modifier = Modifier.size(30.dp))
                    }
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text("Зв'язок з куратором через Telegram", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text("Для швидкого вирішення питань та підтвердження DEMO-операцій", color = CaptionLavender, fontSize = 12.sp)
                    }
                }
                PrimaryNeonButton(text = "Відкрити Telegram") {
                    runCatching {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/crypto_recovery_demo"))
                        context.startActivity(intent)
                    }.onFailure {
                        notice = "Не вдалося відкрити Telegram."
                    }
                }
            }
        }

        // Online Status
        GlowCard(cornerRadius = 18.dp) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(SuccessGreen)
                    )
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("Статус підтримки", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Text("Середній час відповіді: < 1 хв", color = CaptionLavender, fontSize = 12.sp)
                    }
                }
                Text("Онлайн", color = SuccessGreen, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Історія звернень", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
            TextButton(onClick = { showCreateDialog = true }) {
                Text("+ Створити", color = NeonVioletSoft)
            }
        }

        state.tickets.forEach { ticket ->
            GlowCard(
                cornerRadius = 18.dp,
                padding = 14.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFF1F123B)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.SupportAgent, contentDescription = null, tint = NeonVioletSoft, modifier = Modifier.size(20.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(ticket.title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                        Text(ticket.preview, color = CaptionLavender, fontSize = 12.sp, maxLines = 1)
                    }
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = CaptionLavender)
                }
            }
        }

        if (notice != null) {
            Text(notice ?: "", color = NeonVioletSoft, fontSize = 12.sp)
        }
        Spacer(Modifier.height(12.dp))
    }

    if (showCreateDialog) {
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            title = { Text("Нове звернення") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Тема") }, singleLine = true)
                    OutlinedTextField(value = body, onValueChange = { body = it }, label = { Text("Опис (без паролів)") })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onCreateTicket(title, body).onSuccess {
                        title = ""
                        body = ""
                        notice = "Звернення збережено."
                        showCreateDialog = false
                    }.onFailure { err ->
                        notice = err.message
                    }
                }) { Text("Надіслати") }
            },
            dismissButton = {
                TextButton(onClick = { showCreateDialog = false }) { Text("Скасувати") }
            }
        )
    }
}
