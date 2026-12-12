package com.navalha.feature.booking.component

import com.navalha.core.designsystem.component.inkBlock
import com.navalha.core.designsystem.component.PillButton
import com.navalha.core.designsystem.format.NavalhaFormat
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.feature.booking.state.BookingUiState
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@Composable
internal fun OrderSummaryCard(state: BookingUiState, onClear: () -> Unit, modifier: Modifier = Modifier) {
    val details = listOfNotNull(
        state.service?.name,
        state.barber?.name?.substringBefore(' '),
        state.slot?.let { "${NavalhaFormat.relativeDay(it.toLocalDate())}, ${NavalhaFormat.time(it)}" },
    ).joinToString(" · ").ifEmpty { "Nada escolhido ainda" }

    Row(
        modifier
            .fillMaxWidth()
            .padding(end = 4.dp, bottom = 4.dp)
            .inkBlock(NavalhaColors.Card)
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text("TOTAL DO PEDIDO", style = MaterialTheme.typography.labelSmall, color = NavalhaColors.InkSoft)
            AnimatedContent(
                state.service?.priceCents ?: 0,
                transitionSpec = { (slideInVertically { it } + fadeIn()) togetherWith (slideOutVertically { -it } + fadeOut()) },
                label = "total",
            ) { cents ->
                Text(NavalhaFormat.money(cents), style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = NavalhaColors.Ink)
            }
            AnimatedContent(details, transitionSpec = { fadeIn() togetherWith fadeOut() }, label = "details") { text ->
                Text(text, style = MaterialTheme.typography.bodySmall, color = NavalhaColors.InkSoft, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
        AnimatedVisibility(state.hasSelection, enter = fadeIn() + scaleIn(), exit = fadeOut() + scaleOut()) {
            PillButton("Limpar", onClick = onClear, small = true, modifier = Modifier.padding(start = 12.dp))
        }
    }
}
