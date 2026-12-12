package com.navalha.feature.booking.component

import com.navalha.core.designsystem.format.NavalhaFormat
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.core.model.appointment.TimeSlot
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.LocalDateTime

@Composable
internal fun TimeStep(
    days: List<LocalDate>,
    day: LocalDate?,
    slots: List<TimeSlot>,
    loading: Boolean,
    slot: LocalDateTime?,
    barberName: String?,
    onSelectDay: (LocalDate) -> Unit,
    onSelectSlot: (LocalDateTime) -> Unit,
) {
    val free = slots.count { it.available }
    LazyVerticalGrid(
        columns = GridCells.Adaptive(84.dp),
        contentPadding = PaddingValues(top = 4.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                StepTitle("Dia")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
                    items(days, key = { it.toEpochDay() }) { d ->
                        TimePill(
                            text = d.dayOfMonth.toString().padStart(2, '0'),
                            caption = NavalhaFormat.weekdayShort(d),
                            selected = d == day,
                            onClick = { onSelectDay(d) },
                            modifier = Modifier.width(66.dp),
                        )
                    }
                }
                HorizontalDivider(Modifier.padding(top = 18.dp), thickness = 2.dp, color = NavalhaColors.Ink)
            }
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                StepTitle("Horário")
                Text(
                    when {
                        loading -> "Procurando horários livres…"
                        free == 0 -> "Sem horários livres nesse dia${barberName?.let { " com ${it.substringBefore(' ')}" } ?: ""}. Tente outro dia."
                        else -> "$free horários livres${barberName?.let { " com ${it.substringBefore(' ')}" } ?: ""}"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = NavalhaColors.InkSoft,
                )
            }
        }
        items(slots, key = { it.start.toString() }) { s ->
            TimePill(
                text = NavalhaFormat.time(s.start),
                selected = s.start == slot,
                enabled = s.available,
                onClick = { onSelectSlot(s.start) },
                modifier = Modifier.animateItem(),
            )
        }
    }
}
