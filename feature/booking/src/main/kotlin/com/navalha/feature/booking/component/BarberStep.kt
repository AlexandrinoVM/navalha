package com.navalha.feature.booking.component

import com.navalha.core.designsystem.art.CatalogArt
import com.navalha.core.designsystem.art.FlatHead
import com.navalha.core.designsystem.component.Reveal
import com.navalha.core.model.barber.Barber
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun BarberStep(barbers: List<Barber>, selected: Barber?, onSelect: (Barber) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(96.dp),
        contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) { StepTitle("Quem vai te\natender?") }
        itemsIndexed(barbers, key = { _, it -> it.id }) { index, barber ->
            Reveal(index) {
                PickTile(
                    label = barber.name.substringBefore(' '),
                    caption = barber.specialty,
                    selected = barber.id == selected?.id,
                    onClick = { onSelect(barber) },
                ) {
                    FlatHead(CatalogArt.barberLook(barber.id), Modifier.fillMaxSize().padding(top = 6.dp))
                }
            }
        }
    }
}
