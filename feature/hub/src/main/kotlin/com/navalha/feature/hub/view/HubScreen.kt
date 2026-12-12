package com.navalha.feature.hub.view

import com.navalha.core.designsystem.art.ArtIcon
import com.navalha.core.designsystem.art.CatalogArt
import com.navalha.core.designsystem.component.IconTile
import com.navalha.core.designsystem.component.PillButton
import com.navalha.core.designsystem.component.Reveal
import com.navalha.core.designsystem.component.SearchField
import com.navalha.core.designsystem.component.SectionDivider
import com.navalha.core.designsystem.component.TopBar
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.feature.hub.component.NextAppointmentBanner
import com.navalha.feature.hub.component.ProfileHeader
import com.navalha.feature.hub.state.HubActions
import com.navalha.feature.hub.state.HubUiState
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun HubScreen(state: HubUiState, actions: HubActions, modifier: Modifier = Modifier) {
    BoxWithConstraints(modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        val columns = when {
            maxWidth >= 840.dp -> 4
            maxWidth >= 560.dp -> 3
            else -> 2
        }
        val gutter = if (maxWidth >= 600.dp) 40.dp else 28.dp
        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            modifier = Modifier.widthIn(max = 760.dp).fillMaxSize(),
            contentPadding = PaddingValues(start = gutter, end = gutter, bottom = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                TopBar(onMenu = actions.onMenu, center = {
                    SearchField(state.query, actions.onQueryChange, "Buscar serviço", Modifier.padding(end = 12.dp))
                })
            }
            item(span = { GridItemSpan(maxLineSpan) }) {
                Reveal(0) { ProfileHeader(state.userName, onSettings = actions.onMenu, modifier = Modifier.fillMaxWidth()) }
            }
            state.next?.let { next ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Reveal(1) { NextAppointmentBanner(next, actions.onOpenAppointments) }
                }
            }
            item(span = { GridItemSpan(maxLineSpan) }) { Reveal(1) { SectionDivider("Cardápio de serviços", Modifier.padding(top = 8.dp)) } }
            if (state.visibleServices.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Text(
                        "Nenhum serviço com \"${state.query.trim()}\". Tente outro nome.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = NavalhaColors.InkSoft,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
            itemsIndexed(state.visibleServices, key = { _, it -> it.id }) { index, service ->
                Reveal(index + 2, Modifier.animateItem()) {
                    IconTile(
                        label = service.name,
                        badge = service.promoPercent?.let { "$it%\nOFF" },
                        onClick = { actions.onBookService(service) },
                    ) {
                        ArtIcon(CatalogArt.iconFor(service.id), Modifier.fillMaxSize(), color = if (index % 3 == 1) NavalhaColors.Blue else NavalhaColors.Ink)
                    }
                }
            }
            item(span = { GridItemSpan(maxLineSpan) }) {
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    AnimatedVisibility(state.canShowMore, enter = fadeIn() + scaleIn(), exit = fadeOut() + scaleOut()) {
                        PillButton("Ver mais", onClick = actions.onShowMore, small = true)
                    }
                }
            }
        }
    }
}
