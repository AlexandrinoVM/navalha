package com.navalha.core.designsystem.art

import com.navalha.core.designsystem.theme.NavalhaColors

object CatalogArt {
    fun iconFor(serviceId: String): ArtKind = when (serviceId) {
        "corte" -> ArtKind.SCISSORS
        "barba" -> ArtKind.MUSTACHE
        "hidratacao" -> ArtKind.HAIRWASH
        "pigmentacao" -> ArtKind.BOTTLES
        "degrade" -> ArtKind.CLIPPER
        "corte-barba" -> ArtKind.COMBO
        "sobrancelha" -> ArtKind.BROW
        else -> ArtKind.SCISSORS
    }

    fun styleFor(serviceId: String): HeadLook = when (serviceId) {
        "corte" -> HeadLook(HairStyle.CLASSIC)
        "barba" -> HeadLook(HairStyle.BUZZ, BeardStyle.FULL)
        "hidratacao" -> HeadLook(HairStyle.POMPADOUR)
        "pigmentacao" -> HeadLook(HairStyle.FADE, BeardStyle.GOATEE)
        "degrade" -> HeadLook(HairStyle.FADE)
        "corte-barba" -> HeadLook(HairStyle.CLASSIC, BeardStyle.FULL)
        "sobrancelha" -> HeadLook(HairStyle.BUZZ, thickBrows = true)
        else -> HeadLook(HairStyle.CLASSIC)
    }

    fun barberLook(barberId: String): HeadLook = when (barberId) {
        "rafa" -> HeadLook(HairStyle.FADE, BeardStyle.GOATEE, NavalhaColors.SkinDeep, NavalhaColors.SkinDeepShade, shirt = NavalhaColors.Red)
        "ze" -> HeadLook(HairStyle.BALD, BeardStyle.FULL, hairColor = NavalhaColors.HairGray, shirt = NavalhaColors.Ink)
        "lia" -> HeadLook(HairStyle.LONG, hairColor = NavalhaColors.HairLight, shirt = NavalhaColors.Blue)
        else -> HeadLook(HairStyle.CLASSIC)
    }

    val clientLook = HeadLook(HairStyle.CLASSIC, BeardStyle.FULL, shirt = NavalhaColors.Blue)
}
