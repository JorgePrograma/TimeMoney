package org.next.level.software.timemoney.ui.tokens.color

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Interface para tokens de color
 */
interface ColorTokensInterface {
    val Secondary: Color
    val SecondaryLight: Color
    val SecondaryDark: Color
    val background: Color
    val surface: Color
    val surfaceVariant: Color
    val cardDark: Color
    val cardGold: Color
    val textPrimary: Color
    val textSecondary: Color
    val textHint: Color
    val textOnGold: Color
    val textOnDark: Color
    val inputBackground: Color
    val inputBorder: Color
    val inputText: Color
    val buttonPrimary: Color
    val buttonSecondary: Color
    val buttonText: Color
    val buttonTextSecondary: Color
    val border: Color
    val borderLight: Color
    val divider: Color
    val shadow: Color
    val overlay: Color
    val accentGold: Color
    val accentDark: Color
    val accentBlue: Color
}

/**
 * Tokens de color para tema claro
 */
object LightColorTokens : ColorTokensInterface {
    override val Secondary = Color(0xFFF5F5F5)
    override val SecondaryLight = Color(0xFFFAFAFA)
    override val SecondaryDark = Color(0xFFE0E0E0)
    override val background = Color(0xFFFFFFFF)
    override val surface = Color(0xFFFAFAFA)
    override val surfaceVariant = Color(0xFFF5F5F5)
    override val cardDark = Color(0xFF1E3A5F)          // Azul del logo
    override val cardGold = Color(0xFFD4AF37)          // Dorado del logo
    override val textPrimary = Color(0xFF1E3A5F)       // Azul oscuro para texto principal
    override val textSecondary = Color(0xFF424242)
    override val textHint = Color(0xFF9E9E9E)
    override val textOnGold = Color(0xFF1E3A5F)        // Texto azul sobre dorado
    override val textOnDark = Color(0xFFFFFFFF)
    override val inputBackground = Color(0xFFFFFFFF)
    override val inputBorder = Color(0xFFD4AF37)       // Borde dorado
    override val inputText = Color(0xFF1E3A5F)
    override val buttonPrimary = Color(0xFFD4AF37)     // Botón dorado
    override val buttonSecondary = Color(0xFF1E3A5F)   // Botón azul
    override val buttonText = Color(0xFF1E3A5F)        // Texto sobre dorado
    override val buttonTextSecondary = Color(0xFFFFFFFF) // Texto sobre azul
    override val border = Color(0xFFD4AF37)
    override val borderLight = Color(0xFFF4E5B8)
    override val divider = Color(0xFFE0E0E0)
    override val shadow = Color(0x1A000000)
    override val overlay = Color(0x66FFFFFF)
    override val accentGold = Color(0xFFD4AF37)
    override val accentDark = Color(0xFF1E3A5F)
    override val accentBlue = Color(0xFF3A6EA5)
}

/**
 * Tokens de color para tema oscuro
 */
object DarkColorTokens : ColorTokensInterface {
    override val Secondary = Color(0xFF2D5078)
    override val SecondaryLight = Color(0xFF3A6EA5)
    override val SecondaryDark = Color(0xFF152A45)
    override val background = Color(0xFF0D1B2A)        // Azul muy oscuro
    override val surface = Color(0xFF1E3A5F)           // Azul del logo
    override val surfaceVariant = Color(0xFF2D5078)
    override val cardDark = Color(0xFF1E3A5F)
    override val cardGold = Color(0xFFD4AF37)
    override val textPrimary = Color(0xFFD4AF37)       // Dorado para texto principal
    override val textSecondary = Color(0xFFE0E0E0)
    override val textHint = Color(0xFF9E9E9E)
    override val textOnGold = Color(0xFF1E3A5F)
    override val textOnDark = Color(0xFFFFFFFF)
    override val inputBackground = Color(0xFF2D5078)
    override val inputBorder = Color(0xFFD4AF37)
    override val inputText = Color(0xFFE0E0E0)
    override val buttonPrimary = Color(0xFFD4AF37)     // Botón dorado
    override val buttonSecondary = Color(0xFF2D5078)   // Botón azul claro
    override val buttonText = Color(0xFF1E3A5F)
    override val buttonTextSecondary = Color(0xFFFFFFFF)
    override val border = Color(0xFFD4AF37)
    override val borderLight = Color(0xFF3A6EA5)
    override val divider = Color(0xFF2D5078)
    override val shadow = Color(0x40000000)
    override val overlay = Color(0x80000000)
    override val accentGold = Color(0xFFD4AF37)
    override val accentDark = Color(0xFF1E3A5F)
    override val accentBlue = Color(0xFF3A6EA5)
}

/**
 * Objeto principal para acceder a los tokens de color
 */
object ColorTokens {
    @Composable
    fun current(): ColorTokensInterface =
        if (isSystemInDarkTheme()) DarkColorTokens else LightColorTokens

    /**
     * ColorScheme de Material3 para tema oscuro
     */
    val darkScheme = darkColorScheme(
        primary = BaseColors.Primary,                   // Dorado
        onPrimary = Color(0xFF1E3A5F),                 // Azul sobre dorado
        primaryContainer = BaseColors.PrimaryDark,
        onPrimaryContainer = Color(0xFF1E3A5F),

        secondary = BaseColors.Secondary,               // Azul marino
        onSecondary = Color.White,
        secondaryContainer = BaseColors.SecondaryDark,
        onSecondaryContainer = Color(0xFFD4AF37),

        tertiary = BaseColors.AccentBlue,
        onTertiary = Color.White,

        background = Color(0xFF0D1B2A),                // Azul muy oscuro
        onBackground = Color(0xFFE0E0E0),

        surface = Color(0xFF1E3A5F),                   // Azul del logo
        onSurface = Color(0xFFE0E0E0),
        surfaceVariant = Color(0xFF2D5078),
        onSurfaceVariant = Color(0xFFD4AF37),

        error = BaseColors.error,
        onError = Color.White,
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),

        outline = Color(0xFFD4AF37),                   // Bordes dorados
        outlineVariant = Color(0xFF3A6EA5),
        scrim = Color(0x80000000)
    )

    /**
     * ColorScheme de Material3 para tema claro
     */
    val lightScheme = lightColorScheme(
        primary = BaseColors.Primary,                   // Dorado
        onPrimary = Color(0xFF1E3A5F),                 // Azul sobre dorado
        primaryContainer = BaseColors.PrimaryLight,
        onPrimaryContainer = Color(0xFF1E3A5F),

        secondary = BaseColors.Secondary,               // Azul marino
        onSecondary = Color.White,
        secondaryContainer = BaseColors.SecondaryLight,
        onSecondaryContainer = Color(0xFF1E3A5F),

        tertiary = BaseColors.AccentBlue,
        onTertiary = Color.White,

        background = Color(0xFFFFFFFF),
        onBackground = Color(0xFF1E3A5F),

        surface = Color(0xFFFAFAFA),
        onSurface = Color(0xFF1E3A5F),
        surfaceVariant = Color(0xFFF5F5F5),
        onSurfaceVariant = Color(0xFF2D5078),

        error = BaseColors.error,
        onError = Color.White,
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),

        outline = Color(0xFFD4AF37),                   // Bordes dorados
        outlineVariant = Color(0xFFF4E5B8),
        scrim = Color(0x66FFFFFF)
    )
}