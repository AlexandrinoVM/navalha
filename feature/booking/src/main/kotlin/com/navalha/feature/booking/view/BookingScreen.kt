package com.navalha.feature.booking.view

import com.navalha.core.designsystem.component.PillButton
import com.navalha.core.designsystem.component.TopBar
import com.navalha.core.designsystem.motion.NavalhaMotion
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.feature.booking.component.BarberStep
import com.navalha.feature.booking.component.ConfirmStep
import com.navalha.feature.booking.component.ConfirmedView
import com.navalha.feature.booking.component.OrderSummaryCard
import com.navalha.feature.booking.component.ServiceStep
import com.navalha.feature.booking.component.TimeStep
import com.navalha.feature.booking.state.BookingActions
import com.navalha.feature.booking.state.BookingStep
import com.navalha.feature.booking.state.BookingUiState
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BookingScreen(state: BookingUiState, actions: BookingActions, modifier: Modifier = Modifier) {
    BackHandler(enabled = state.step.ordinal > 0 && state.confirmed == null, onBack = actions.onBack)

    BoxWithConstraints(modifier.fillMaxSize().imePadding(), contentAlignment = Alignment.TopCenter) {
        val gutter = if (maxWidth >= 600.dp) 40.dp else 24.dp
        val confirmed = state.confirmed
        if (confirmed != null) {
            Box(Modifier.fillMaxSize().padding(horizontal = gutter), contentAlignment = Alignment.Center) {
                ConfirmedView(confirmed, actions.onSeeAppointments, actions.onStartOver)
            }
            return@BoxWithConstraints
        }

        Column(Modifier.widthIn(max = 640.dp).fillMaxSize().padding(horizontal = gutter)) {
            TopBar(
                onMenu = actions.onMenu,
                onBack = if (state.step.ordinal > 0) actions.onBack else null,
                center = {
                    Text(
                        "PASSO ${state.step.ordinal + 1} / ${BookingStep.entries.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = NavalhaColors.InkSoft,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    )
                },
            )
            OrderSummaryCard(state, onClear = actions.onStartOver, modifier = Modifier.padding(top = 4.dp, bottom = 18.dp))
            AnimatedVisibility(state.error != null, enter = expandVertically() + fadeIn(), exit = shrinkVertically() + fadeOut()) {
                Text(state.error.orEmpty(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 12.dp))
            }
            StepBody(state, actions, Modifier.weight(1f))
            Row(Modifier.fillMaxWidth().padding(vertical = 16.dp)) {
                PillButton(
                    text = if (state.step == BookingStep.CONFIRM) "Confirmar horário" else "Continuar",
                    onClick = actions.onNext,
                    enabled = state.canAdvance,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
private fun StepBody(state: BookingUiState, actions: BookingActions, modifier: Modifier) {
    val animate = NavalhaMotion.enabled()
    AnimatedContent(
        targetState = state.step,
        transitionSpec = {
            val direction = if (targetState.ordinal > initialState.ordinal) 1 else -1
            if (!animate) {
                fadeIn() togetherWith fadeOut()
            } else {
                (slideInHorizontally(NavalhaMotion.slide) { it / 3 * direction } + fadeIn()) togetherWith
                    (slideOutHorizontally(NavalhaMotion.slide) { -it / 3 * direction } + fadeOut()) using SizeTransform(clip = false)
            }
        },
        label = "booking-step",
        modifier = modifier.fillMaxWidth(),
    ) { step ->
        when (step) {
            BookingStep.SERVICE -> ServiceStep(state.visibleServices, state.category, state.service, actions.onSelectCategory, actions.onSelectService)
            BookingStep.BARBER -> BarberStep(state.barbers, state.barber, actions.onSelectBarber)
            BookingStep.TIME -> TimeStep(
                days = state.days,
                day = state.day,
                slots = state.slots,
                loading = state.loadingSlots,
                slot = state.slot,
                barberName = state.barber?.name,
                onSelectDay = actions.onSelectDay,
                onSelectSlot = actions.onSelectSlot,
            )
            BookingStep.CONFIRM -> ConfirmStep(state, actions.onNameChange, actions.onNext)
        }
    }
}
