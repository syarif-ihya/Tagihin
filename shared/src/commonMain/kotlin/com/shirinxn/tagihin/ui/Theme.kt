package com.shirinxn.tagihin.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ---- Warna brand yang TETAP sama di kedua tema (lime + hitam pekat sesuai referensi) ----
object TagihinColors {
    val Lime = Color(0xFFD6FF3F)
    val LimeDark = Color(0xFFB8E62E)
    val Black = Color(0xFF111111)
    val BlackSoft = Color(0xFF1C1C1E)
    val Danger = Color(0xFFFF5A5F)
    val Warning = Color(0xFFFFB020)
    val Success = Color(0xFF2ECC71)
}

// ---- Skema TERANG ----
private val LightScheme = lightColorScheme(
    primary = TagihinColors.Lime,
    onPrimary = TagihinColors.Black,
    background = Color(0xFFF5F5F2),       // putih krem, seperti referensi
    onBackground = Color(0xFF111111),
    surface = Color(0xFFFFFFFF),          // kartu putih
    onSurface = Color(0xFF111111),
    surfaceVariant = Color(0xFFF0F0ED),
    onSurfaceVariant = Color(0xFF8A8A8E), // teks sekunder
    outlineVariant = Color(0xFFEAEAEA),   // divider/border tipis
    secondary = TagihinColors.Black,
    onSecondary = Color.White,
    error = TagihinColors.Danger,
)

// ---- Skema GELAP ----
private val DarkScheme = darkColorScheme(
    primary = TagihinColors.Lime,
    onPrimary = TagihinColors.Black,
    background = Color(0xFF0E0E0F),       // hitam pekat
    onBackground = Color(0xFFF2F2F0),
    surface = Color(0xFF1C1C1E),          // kartu abu gelap
    onSurface = Color(0xFFF2F2F0),
    surfaceVariant = Color(0xFF26262A),
    onSurfaceVariant = Color(0xFFA0A0A5), // teks sekunder
    outlineVariant = Color(0xFF2E2E32),   // divider/border tipis
    secondary = TagihinColors.Lime,
    onSecondary = TagihinColors.Black,
    error = TagihinColors.Danger,
)

// Catatan: typography sengaja TIDAK menetapkan warna teks secara hardcode,
// supaya Text() otomatis ikut warna kontras dari tema aktif (LocalContentColor).
private val TagihinTypography = Typography(
    headlineSmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp),
    titleLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 18.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp),
    bodyLarge = TextStyle(fontWeight = FontWeight.Normal, fontSize = 15.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.Normal, fontSize = 13.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.Medium, fontSize = 13.sp),
)

@Composable
fun TagihinTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkScheme else LightScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = TagihinTypography,
        content = content
    )
}
