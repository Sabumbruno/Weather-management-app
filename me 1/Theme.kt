package com.quickbite.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ── Brand colours ─────────────────────────────────────────────────────────────
val Orange500   = Color(0xFFE87722)
val Orange100   = Color(0xFFFFF0E0)
val Blue700     = Color(0xFF1E5FA8)
val Blue50      = Color(0xFFEFF5FF)
val Green500    = Color(0xFF217346)
val Surface     = Color(0xFFFAFAFA)
val SurfaceDark = Color(0xFF1C1C1E)
val TextPrimary = Color(0xFF1A1A1A)
val TextSecondary = Color(0xFF6B7280)
val Divider     = Color(0xFFE5E7EB)

private val LightColors = lightColorScheme(
    primary         = Orange500,
    onPrimary       = Color.White,
    primaryContainer = Orange100,
    secondary       = Blue700,
    onSecondary     = Color.White,
    background      = Surface,
    surface         = Color.White,
    onBackground    = TextPrimary,
    onSurface       = TextPrimary,
    outline         = Divider
)

private val DarkColors = darkColorScheme(
    primary         = Orange500,
    onPrimary       = Color.White,
    primaryContainer = Color(0xFF7A3700),
    secondary       = Color(0xFF90CAF9),
    background      = SurfaceDark,
    surface         = Color(0xFF2C2C2E),
    onBackground    = Color(0xFFF2F2F7),
    onSurface       = Color(0xFFF2F2F7),
)

@Composable
fun QuickBiteTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        content     = content
    )
}
