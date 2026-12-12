package com.navalha.core.designsystem.art

import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.ui.graphics.Color

data class HeadLook(
    val hair: HairStyle,
    val beard: BeardStyle = BeardStyle.NONE,
    val skin: Color = NavalhaColors.Skin,
    val skinShade: Color = NavalhaColors.SkinShade,
    val hairColor: Color = NavalhaColors.Hair,
    val shirt: Color = NavalhaColors.Blue,
    val thickBrows: Boolean = false,
)
