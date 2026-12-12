package com.navalha.core.designsystem.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Barber-pole palette: warm newsprint paper, near-black ink, signal red and pole blue.
 * Surfaces are flat; depth comes from ink borders and hard offset shadows, never blur.
 */
object NavalhaColors {
    val Paper = Color(0xFFF2EEE3)
    val PaperDeep = Color(0xFFE5DFD0)
    val Card = Color(0xFFFBF9F4)
    val Ink = Color(0xFF17140F)
    val InkSoft = Color(0xFF6B655A)
    val Red = Color(0xFFD1271D)
    val RedDeep = Color(0xFFA11B13)
    val Blue = Color(0xFF1F47A8)
    val BlueSoft = Color(0xFFD9E0F1)
    val OnInk = Paper

    val Skin = Color(0xFFE3B08A)
    val SkinShade = Color(0xFFC99370)
    val SkinDeep = Color(0xFFA9714C)
    val SkinDeepShade = Color(0xFF8E5C3C)
    val Hair = Color(0xFF2A221F)
    val HairLight = Color(0xFF6E5B51)
    val HairGray = Color(0xFF9097A0)

    val Scheme = lightColorScheme(
        primary = Red,
        onPrimary = Card,
        primaryContainer = Red,
        onPrimaryContainer = Card,
        secondary = Blue,
        onSecondary = Card,
        secondaryContainer = BlueSoft,
        onSecondaryContainer = Blue,
        tertiary = Ink,
        onTertiary = Paper,
        background = Paper,
        onBackground = Ink,
        surface = Paper,
        onSurface = Ink,
        surfaceVariant = PaperDeep,
        onSurfaceVariant = InkSoft,
        surfaceContainer = Card,
        surfaceContainerHigh = Card,
        surfaceContainerHighest = Card,
        surfaceContainerLow = Paper,
        surfaceTint = Paper,
        inverseSurface = Ink,
        inverseOnSurface = Paper,
        outline = Ink,
        outlineVariant = PaperDeep,
        error = RedDeep,
        onError = Card,
    )
}
