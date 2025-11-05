package org.next.level.software.timemoney.ui.theme

/**
 * Design Tokens - Foundation of Atomic Design
 * Complete token system with light and dark theme support
 * Consolidated color palette for the application
 */
object TimeMoneyTokens {

    // Color Tokens - Consolidated palette
    object Colors {
        // Primary Colors - Blue theme
        const val PrimaryMain = 0xFF1976D2
        const val PrimaryLight = 0xFF42A5F5
        const val PrimaryDark = 0xFF1565C0
        const val PrimaryContainer = 0xFFE3F2FD
        const val OnPrimary = 0xFFFFFFFF

        // Secondary Colors - Pink/Red theme
        const val SecondaryMain = 0xFFDC004E
        const val SecondaryLight = 0xFFFF5983
        const val SecondaryDark = 0xFF9A0036
        const val SecondaryContainer = 0xFFFFEBEE
        const val OnSecondary = 0xFFFFFFFF

        // Surface Colors
        const val SurfaceMain = 0xFFFFFFFF
        const val SurfaceVariant = 0xFFF5F5F5
        const val SurfaceDark = 0xFF121212
        const val SurfaceDarkVariant = 0xFF1E1E1E
        const val OnSurface = 0xFF000000
        const val OnSurfaceVariant = 0xFF757575
        const val OnSurfaceDark = 0xFFFFFFFF
        const val OnSurfaceDarkVariant = 0xFFB3B3B3

        // Error Colors - Red
        const val ErrorMain = 0xFFD32F2F
        const val ErrorLight = 0xFFEF5350
        const val ErrorDark = 0xFFC62828
        const val OnError = 0xFFFFFFFF

        // Success Colors - Green
        const val SuccessMain = 0xFF388E3C
        const val SuccessLight = 0xFF4CAF50
        const val SuccessDark = 0xFF2E7D32
        const val OnSuccess = 0xFFFFFFFF

        // Warning Colors - Orange
        const val WarningMain = 0xFFF57C00
        const val WarningLight = 0xFFFFB74D
        const val WarningDark = 0xFFE65100
        const val OnWarning = 0xFF000000

        // Info Colors - Blue
        const val InfoMain = 0xFF1976D2
        const val InfoLight = 0xFF42A5F5
        const val InfoDark = 0xFF1565C0
        const val OnInfo = 0xFFFFFFFF

        // Background Colors
        const val BackgroundLight = 0xFFFFFFFF
        const val BackgroundDark = 0xFF121212
        const val OnBackgroundLight = 0xFF000000
        const val OnBackgroundDark = 0xFFFFFFFF

        // Outline Colors
        const val OutlineLight = 0xFFBDBDBD
        const val OutlineDark = 0xFF5F5F5F
    }

    // Typography Tokens
    object Typography {
        // Font Families
        const val FontFamilyPrimary = "System"
        const val FontFamilySecondary = "System"

        // Font Sizes (in sp)
        const val FontSizeDisplayLarge = 57.0
        const val FontSizeDisplayMedium = 45.0
        const val FontSizeDisplaySmall = 36.0

        const val FontSizeHeadlineLarge = 32.0
        const val FontSizeHeadlineMedium = 28.0
        const val FontSizeHeadlineSmall = 24.0

        const val FontSizeTitleLarge = 22.0
        const val FontSizeTitleMedium = 16.0
        const val FontSizeTitleSmall = 14.0

        const val FontSizeBodyLarge = 16.0
        const val FontSizeBodyMedium = 14.0
        const val FontSizeBodySmall = 12.0

        const val FontSizeLabelLarge = 14.0
        const val FontSizeLabelMedium = 12.0
        const val FontSizeLabelSmall = 11.0

        // Font Weights
        const val FontWeightLight = 300
        const val FontWeightRegular = 400
        const val FontWeightMedium = 500
        const val FontWeightSemiBold = 600
        const val FontWeightBold = 700
        const val FontWeightExtraBold = 800

        // Line Heights
        const val LineHeightTight = 1.2
        const val LineHeightNormal = 1.5
        const val LineHeightRelaxed = 1.7

        // Letter Spacing
        const val LetterSpacingTight = -0.02
        const val LetterSpacingNormal = 0.0
        const val LetterSpacingWide = 0.02
    }

    // Spacing Tokens
    object Spacing {
        const val Space0 = 0.0
        const val Space4 = 4.0
        const val Space8 = 8.0
        const val Space12 = 12.0
        const val Space16 = 16.0
        const val Space20 = 20.0
        const val Space24 = 24.0
        const val Space32 = 32.0
        const val Space40 = 40.0
        const val Space48 = 48.0
        const val Space56 = 56.0
        const val Space64 = 64.0
        const val Space72 = 72.0
        const val Space80 = 80.0
        const val Space96 = 96.0
    }

    // Size Tokens
    object Size {
        // Icon Sizes
        const val IconExtraSmall = 12.0
        const val IconSmall = 16.0
        const val IconMedium = 20.0
        const val IconLarge = 24.0
        const val IconExtraLarge = 32.0
        const val IconExtraExtraLarge = 48.0

        // Component Heights
        const val ComponentHeightSmall = 32.0
        const val ComponentHeightMedium = 40.0
        const val ComponentHeightLarge = 48.0
        const val ComponentHeightExtraLarge = 56.0

        // Border Widths
        const val BorderWidthThin = 1.0
        const val BorderWidthMedium = 2.0
        const val BorderWidthThick = 4.0

        // Border Radius
        const val BorderRadiusNone = 0.0
        const val BorderRadiusExtraSmall = 2.0
        const val BorderRadiusSmall = 4.0
        const val BorderRadiusMedium = 8.0
        const val BorderRadiusLarge = 12.0
        const val BorderRadiusExtraLarge = 16.0
        const val BorderRadiusFull = 999.0
    }

    // Opacity Tokens
    object Opacity {
        const val Opacity0 = 0.0
        const val Opacity10 = 0.1
        const val Opacity20 = 0.2
        const val Opacity30 = 0.3
        const val Opacity40 = 0.4
        const val Opacity50 = 0.5
        const val Opacity60 = 0.6
        const val Opacity70 = 0.7
        const val Opacity80 = 0.8
        const val Opacity90 = 0.9
        const val Opacity100 = 1.0
    }

    // Elevation Tokens (Shadows)
    object Elevation {
        const val Elevation0 = 0.0
        const val Elevation1 = 1.0
        const val Elevation2 = 2.0
        const val Elevation4 = 4.0
        const val Elevation6 = 6.0
        const val Elevation8 = 8.0
        const val Elevation12 = 12.0
        const val Elevation16 = 16.0
        const val Elevation24 = 24.0
    }

    // Animation Tokens
    object Animation {
        const val DurationFast = 150
        const val DurationNormal = 300
        const val DurationSlow = 500

        const val EasingLinear = "Linear"
        const val EasingEaseIn = "EaseIn"
        const val EasingEaseOut = "EaseOut"
        const val EasingEaseInOut = "EaseInOut"
    }

    // Breakpoint Tokens (for responsive design)
    object Breakpoint {
        const val MobileSmall = 320.0
        const val MobileMedium = 375.0
        const val MobileLarge = 425.0
        const val TabletSmall = 600.0
        const val TabletMedium = 768.0
        const val TabletLarge = 1024.0
        const val DesktopSmall = 1200.0
        const val DesktopMedium = 1440.0
        const val DesktopLarge = 1920.0
    }
}