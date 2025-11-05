package org.next.level.software.timemoney.ui.theme

/**
 * Sistema de espaciado de TimeMoney
 * Define los espacios consistentes en toda la aplicación
 * Basado en una escala de 4dp
 */
object TimeMoneySpacing {
    // Espaciado base (múltiplos de 4)
    const val Space0 = 0
    const val Space2 = 2
    const val Space4 = 4
    const val Space8 = 8
    const val Space12 = 12
    const val Space16 = 16
    const val Space20 = 20
    const val Space24 = 24
    const val Space28 = 28
    const val Space32 = 32
    const val Space36 = 36
    const val Space40 = 40
    const val Space48 = 48
    const val Space56 = 56
    const val Space64 = 64
    const val Space72 = 72
    const val Space80 = 80
    const val Space96 = 96
    const val Space128 = 128

    // Espaciado semántico (nombres descriptivos)
    const val None = Space0
    const val XSmall = Space4
    const val Small = Space8
    const val Medium = Space16
    const val Large = Space24
    const val XLarge = Space32
    const val XXLarge = Space48
    const val XXXLarge = Space64

    // Espaciado para componentes específicos
    object Button {
        const val PaddingHorizontal = Space16
        const val PaddingVertical = Space12
        const val Height = Space48
        const val MinWidth = Space64
    }

    object TextField {
        const val PaddingHorizontal = Space16
        const val PaddingVertical = Space12
        const val Height = Space64
        const val IconSize = Space24
    }

    object Card {
        const val Padding = Space16
        const val Margin = Space8
        const val Elevation = Space4
        const val CornerRadius = Space12
    }

    object Screen {
        const val HorizontalPadding = Space16
        const val VerticalPadding = Space16
        const val ContentPadding = Space24
        const val SectionSpacing = Space32
    }

    object List {
        const val ItemPadding = Space16
        const val ItemSpacing = Space8
        const val DividerHeight = 1
    }

    object Icon {
        const val Small = Space16
        const val Medium = Space24
        const val Large = Space32
        const val XLarge = Space48
    }

    object Dialog {
        const val Padding = Space24
        const val ButtonSpacing = Space8
        const val TitleSpacing = Space16
    }

    object BottomSheet {
        const val Padding = Space24
        const val HandleHeight = Space4
        const val HandleWidth = Space32
    }

    object AppBar {
        const val Height = Space56
        const val IconSize = Space24
        const val IconPadding = Space16
    }
}

/**
 * Extension para usar dp directamente
 * Ejemplo: TimeMoneySpacing.Space16.dp
 */
val Int.dp: Int get() = this