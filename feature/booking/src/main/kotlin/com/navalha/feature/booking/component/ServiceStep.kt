package com.navalha.feature.booking.component

import com.navalha.core.designsystem.art.CatalogArt
import com.navalha.core.designsystem.art.FlatHead
import com.navalha.core.designsystem.component.CategoryChip
import com.navalha.core.designsystem.component.Reveal
import com.navalha.core.designsystem.format.NavalhaFormat
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.core.model.service.BarberService
import com.navalha.core.model.service.ServiceCategory
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun ServiceStep(
    services: List<BarberService>,
    category: ServiceCategory?,
    selected: BarberService?,
    onSelectCategory: (ServiceCategory?) -> Unit,
    onSelect: (BarberService) -> Unit,
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(96.dp),
        contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                StepTitle("Categorias")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.padding(top = 10.dp)) {
                    item { CategoryChip("Todos", selected = category == null, onClick = { onSelectCategory(null) }) }
                    items(ServiceCategory.entries) { c -> CategoryChip(c.label, selected = category == c, onClick = { onSelectCategory(c) }) }
                }
                HorizontalDivider(Modifier.padding(top = 18.dp), thickness = 2.dp, color = NavalhaColors.Ink)
            }
        }
        item(span = { GridItemSpan(maxLineSpan) }) { StepTitle("Escolha seu\nestilo") }
        itemsIndexed(services, key = { _, it -> it.id }) { index, service ->
            Reveal(index, Modifier.animateItem()) {
                PickTile(
                    label = service.name,
                    caption = "${NavalhaFormat.money(service.priceCents)} · ${NavalhaFormat.duration(service.durationMinutes)}",
                    selected = service.id == selected?.id,
                    onClick = { onSelect(service) },
                ) {
                    FlatHead(CatalogArt.styleFor(service.id), Modifier.fillMaxSize().padding(top = 6.dp))
                }
            }
        }
    }
}
