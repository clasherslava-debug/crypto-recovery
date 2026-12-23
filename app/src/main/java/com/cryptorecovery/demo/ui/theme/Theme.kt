package com.cryptorecovery.demo.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val ObsidianBg = Color(0xFF05030A)
val NavBg = Color(0xFF0A0712)
val CardSurface = Color(0xFF0E0A18)
val CardElevated = Color(0xFF150E26)
val NeonViolet = Color(0xFF762BFF)
val NeonVioletBright = Color(0xFFA259FF)
val NeonVioletSoft = Color(0xFFA770FF)
val CaptionLavender = Color(0xFFB2A4D8)
val SuccessGreen = Color(0xFF22C55E)
val DangerRose = Color(0xFFFB7185)
val GoldAccent = Color(0xFFFBBF24)

private val CryptoColorScheme = darkColorScheme(
    primary = NeonViolet,
    secondary = NeonVioletSoft,
    background = ObsidianBg,
    surface = CardSurface,
    surfaceVariant = CardElevated,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFFF8F7FC),
    onSurface = Color(0xFFF8F7FC),
    onSurfaceVariant = CaptionLavender,
    error = DangerRose
)

@Composable
fun CryptoRecoveryTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CryptoColorScheme,
        content = content
    )
}
