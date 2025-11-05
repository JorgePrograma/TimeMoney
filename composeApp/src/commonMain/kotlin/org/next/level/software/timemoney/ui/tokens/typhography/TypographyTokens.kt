package org.next.level.software.timemoney.ui.tokens.typhography

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import org.next.level.software.timemoney.ui.tokens.color.BaseColors
import org.next.level.software.timemoney.ui.tokens.color.DarkColorTokens
import org.next.level.software.timemoney.ui.tokens.color.LightColorTokens

object TypographyTokens {

    // Estilos base compartidos entre temas
    private val baseHeadline1 = TextStyle(
        fontSize = 32.0.sp, fontWeight = FontWeight.Bold, lineHeight = 1.25.em, letterSpacing = 2.sp
    )

    private val baseHeadline2 = TextStyle(
        fontSize = 28.0.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 1.29.em,
        letterSpacing = (-0.5).sp
    )

    private val baseHeadline3 = TextStyle(
        fontSize = 24.0.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 1.33.em,
        letterSpacing = 0.0.sp
    )

    private val baseBody1 = TextStyle(
        fontSize = 16.0.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 1.5.em,
        letterSpacing = 0.15.sp
    )

    private val baseBody2 = TextStyle(
        fontSize = 14.0.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 1.43.em,
        letterSpacing = 0.25.sp
    )

    private val baseButton = TextStyle(
        fontSize = 16.0.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp
    )

    private val baseCaption = TextStyle(
        fontSize = 12.0.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 1.33.em,
        letterSpacing = 0.4.sp
    )

    private val baseOverline = TextStyle(
        fontSize = 10.0.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 1.6.em,
        letterSpacing = 1.5.sp
    )

    // Tipografía para tema oscuro
    val darkTypography = Typography(
        headline1 = baseHeadline1.copy(color = BaseColors.Primary),
        headline2 = baseHeadline2.copy(color = BaseColors.Primary),
        headline3 = baseHeadline3.copy(color = BaseColors.Primary),
        body1 = baseBody1.copy(color = DarkColorTokens.textOnDark),
        body2 = baseBody2.copy(color = DarkColorTokens.textSecondary),
        button = baseButton.copy(color = DarkColorTokens.buttonText),
        caption = baseCaption.copy(color = DarkColorTokens.textSecondary),
        overline = baseOverline.copy(color = DarkColorTokens.textSecondary)
    )

    // Tipografía para tema claro
    val lightTypography = Typography(
        headline1 = baseHeadline1.copy(color = BaseColors.Primary),
        headline2 = baseHeadline2.copy(color = BaseColors.Primary),
        headline3 = baseHeadline3.copy(color = BaseColors.Primary),
        body1 = baseBody1.copy(color = LightColorTokens.textPrimary),
        body2 = baseBody2.copy(color = LightColorTokens.textSecondary),
        button = baseButton.copy(color = LightColorTokens.buttonText),
        caption = baseCaption.copy(color = LightColorTokens.textSecondary),
        overline = baseOverline.copy(color = LightColorTokens.textSecondary)
    )

    @Composable
    fun current(): Typography {
        return if (isSystemInDarkTheme()) darkTypography else lightTypography
    }
}

val LocalAppTypography = compositionLocalOf { TypographyTokens.darkTypography }