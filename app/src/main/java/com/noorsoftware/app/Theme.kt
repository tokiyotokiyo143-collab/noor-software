package com.noorsoftware.app

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Tokens copied from the shipped v129 page, dark theme.
val BgApp = Color(0xFF000000)
val BgCard = Color(0xE0101014)
val BgCardSolid = Color(0xFF101014)
val BgElevated = Color(0xEB18181E)
val BgInput = Color(0xFF08080B)
val BgHeader = Color(0xDB040407)
val BorderSubtle = Color(0x17FFFFFF)
val BorderNeon = Color(0x5CFF1F8E)
val TextPrimary = Color(0xFFF5F5F7)
val TextSecondary = Color(0xFFC9CDD6)
val TextMuted = Color(0xFF8E929E)
val Accent = Color(0xFFFF1F8E)
val AccentHover = Color(0xFFC20A72)
val AccentGlow = Color(0x4DFF1F8E)
val AccentSoft = Color(0x26FF1F8E)

val CardShape = RoundedCornerShape(18.dp)
val TileShape = RoundedCornerShape(16.dp)
val ChipShape = RoundedCornerShape(14.dp)

val Jakarta = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

private val NoorTypography = Typography().let { base ->
    base.copy(
        bodyLarge = base.bodyLarge.copy(fontFamily = Jakarta),
        bodyMedium = base.bodyMedium.copy(fontFamily = Jakarta),
        bodySmall = base.bodySmall.copy(fontFamily = Jakarta),
        titleLarge = base.titleLarge.copy(fontFamily = Jakarta),
        titleMedium = base.titleMedium.copy(fontFamily = Jakarta),
        titleSmall = base.titleSmall.copy(fontFamily = Jakarta),
        labelLarge = base.labelLarge.copy(fontFamily = Jakarta),
        labelMedium = base.labelMedium.copy(fontFamily = Jakarta),
        labelSmall = base.labelSmall.copy(fontFamily = Jakarta),
        headlineSmall = base.headlineSmall.copy(fontFamily = Jakarta),
        headlineMedium = base.headlineMedium.copy(fontFamily = Jakarta)
    )
}

private val Scheme = darkColorScheme(
    background = BgApp,
    surface = BgCardSolid,
    primary = Accent,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun NoorTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Scheme, typography = NoorTypography, content = content)
}
