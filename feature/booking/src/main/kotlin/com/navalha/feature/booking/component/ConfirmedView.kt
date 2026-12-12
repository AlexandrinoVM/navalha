package com.navalha.feature.booking.component

import androidx.compose.foundation.border
import com.navalha.core.designsystem.component.inkBlock
import com.navalha.core.designsystem.art.Avatar
import com.navalha.core.designsystem.art.CatalogArt
import com.navalha.core.designsystem.art.Glyph
import com.navalha.core.designsystem.art.GlyphKind
import com.navalha.core.designsystem.component.PillButton
import com.navalha.core.designsystem.component.Reveal
import com.navalha.core.designsystem.format.NavalhaFormat
import com.navalha.core.designsystem.motion.NavalhaMotion
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.core.model.appointment.Appointment
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
internal fun ConfirmedView(appointment: Appointment, onSeeAppointments: () -> Unit, onStartOver: () -> Unit, modifier: Modifier = Modifier) {
    val animate = NavalhaMotion.enabled()
    val pop = remember { Animatable(if (animate) 0f else 1f) }
    LaunchedEffect(Unit) {
        if (animate) pop.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow))
    }
    Column(
        modifier.widthIn(max = 460.dp).fillMaxWidth().verticalScroll(rememberScrollState()).padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Box(
            Modifier
                .size(96.dp)
                .graphicsLayer {
                    scaleX = pop.value
                    scaleY = pop.value
                    rotationZ = (1f - pop.value) * -40f
                }
                .background(NavalhaColors.Red)
                .border(3.dp, NavalhaColors.Ink),
            contentAlignment = Alignment.Center,
        ) { Glyph(GlyphKind.CHECK, Modifier.size(52.dp), tint = NavalhaColors.Card) }
        Reveal(1) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Tá marcado.", style = MaterialTheme.typography.displayMedium, color = NavalhaColors.Ink)
                Text("Chegue 5 minutos antes. Para desmarcar, vá em Meus horários.", style = MaterialTheme.typography.bodyMedium, color = NavalhaColors.InkSoft, textAlign = TextAlign.Center)
            }
        }
        Reveal(2) {
            Row(
                Modifier.fillMaxWidth().padding(end = 4.dp, bottom = 4.dp).inkBlock(NavalhaColors.Card).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Avatar(CatalogArt.barberLook(appointment.barber.id), size = 56.dp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(appointment.service.name, style = MaterialTheme.typography.titleMedium, color = NavalhaColors.Ink)
                    Text("com ${appointment.barber.name}", style = MaterialTheme.typography.bodySmall, color = NavalhaColors.InkSoft)
                    Text(
                        "${NavalhaFormat.relativeDay(appointment.start.toLocalDate())}, ${NavalhaFormat.dayMonth(appointment.start.toLocalDate())}",
                        style = MaterialTheme.typography.bodySmall,
                        color = NavalhaColors.InkSoft,
                    )
                }
                Text(NavalhaFormat.time(appointment.start), style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = NavalhaColors.Red)
            }
        }
        Reveal(3) {
            Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                PillButton("Ver meus horários", onClick = onSeeAppointments, modifier = Modifier.fillMaxWidth())
                PillButton("Agendar outro", onClick = onStartOver, outlined = true, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}
