package com.navalha.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object NavalhaTypography {
    private val display = TextStyle(fontFamily = NavalhaFonts.Display, fontWeight = FontWeight.Bold)
    private val sans = TextStyle(fontFamily = NavalhaFonts.Sans)
    private val mono = TextStyle(fontFamily = NavalhaFonts.Mono, fontWeight = FontWeight.Bold)

    val typography = Typography(
        displayLarge = display.copy(fontWeight = FontWeight.Black, fontSize = 54.sp, lineHeight = 54.sp, letterSpacing = (-2).sp),
        displayMedium = display.copy(fontSize = 38.sp, lineHeight = 40.sp, letterSpacing = (-1).sp),
        displaySmall = display.copy(fontSize = 32.sp, lineHeight = 34.sp, letterSpacing = (-0.8).sp),
        headlineMedium = display.copy(fontSize = 32.sp, lineHeight = 34.sp, letterSpacing = (-0.8).sp),
        headlineSmall = display.copy(fontSize = 26.sp, lineHeight = 28.sp, letterSpacing = (-0.5).sp),
        titleLarge = sans.copy(fontWeight = FontWeight.Black, fontSize = 20.sp, lineHeight = 24.sp, letterSpacing = (-0.3).sp),
        titleMedium = sans.copy(fontWeight = FontWeight.Bold, fontSize = 16.sp, lineHeight = 20.sp),
        titleSmall = sans.copy(fontWeight = FontWeight.Bold, fontSize = 14.sp, lineHeight = 18.sp),
        bodyLarge = sans.copy(fontSize = 16.sp, lineHeight = 24.sp),
        bodyMedium = sans.copy(fontSize = 14.sp, lineHeight = 20.sp),
        bodySmall = sans.copy(fontSize = 12.sp, lineHeight = 16.sp),
        labelLarge = mono.copy(fontSize = 14.sp, lineHeight = 18.sp, letterSpacing = 1.6.sp),
        labelMedium = mono.copy(fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 1.2.sp),
        labelSmall = mono.copy(fontWeight = FontWeight.Normal, fontSize = 11.sp, lineHeight = 14.sp, letterSpacing = 0.8.sp),
    )
}
