package com.navalha.feature.appointments.view

import com.navalha.core.designsystem.component.Reveal
import com.navalha.core.designsystem.component.TopBar
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.feature.appointments.component.AppointmentCard
import com.navalha.feature.appointments.component.CancelDialog
import com.navalha.feature.appointments.component.EmptyAppointments
import com.navalha.feature.appointments.state.AppointmentsActions
import com.navalha.feature.appointments.state.AppointmentsUiState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AppointmentsScreen(state: AppointmentsUiState, actions: AppointmentsActions, modifier: Modifier = Modifier) {
    val snackbar = remember { SnackbarHostState() }
    LaunchedEffect(state.message) {
        state.message?.let {
            snackbar.showSnackbar(it)
            actions.onMessageShown()
        }
    }

    BoxWithConstraints(modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        val gutter = if (maxWidth >= 600.dp) 40.dp else 24.dp
        LazyVerticalGrid(
            columns = GridCells.Adaptive(320.dp),
            contentPadding = PaddingValues(start = gutter, end = gutter, bottom = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.widthIn(max = 1100.dp).fillMaxSize(),
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) { TopBar(onMenu = actions.onMenu) }
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column(Modifier.padding(bottom = 6.dp)) {
                    Text("Meus horários", style = MaterialTheme.typography.headlineMedium, color = NavalhaColors.Ink)
                    Text(
                        when (state.items.size) {
                            0 -> "Nada marcado por enquanto"
                            1 -> "1 horário marcado"
                            else -> "${state.items.size} horários marcados"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = NavalhaColors.InkSoft,
                    )
                }
            }
            if (state.loaded && state.items.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) { EmptyAppointments(actions.onBook, Modifier.padding(top = 48.dp)) }
            }
            itemsIndexed(state.items, key = { _, it -> it.id }) { index, appointment ->
                Reveal(index, Modifier.animateItem()) { AppointmentCard(appointment, onCancel = { actions.onAskCancel(appointment) }) }
            }
        }
        Box(Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.BottomCenter) { SnackbarHost(snackbar) }
    }

    state.pendingCancel?.let { CancelDialog(it, actions.onConfirmCancel, actions.onDismissCancel) }
}
