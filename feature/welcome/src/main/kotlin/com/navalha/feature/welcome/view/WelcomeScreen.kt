package com.navalha.feature.welcome.view

import com.navalha.core.designsystem.art.NavalhaLogo
import com.navalha.core.designsystem.component.PillButton
import com.navalha.core.designsystem.component.PoleStripe
import com.navalha.core.designsystem.component.Reveal
import com.navalha.core.designsystem.motion.NavalhaMotion
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp

@Composable
fun WelcomeScreen(onBookNow: () -> Unit, onLogin: () -> Unit, modifier: Modifier = Modifier) {
    val animate = NavalhaMotion.enabled()
    val phase by if (animate) {
        rememberInfiniteTransition(label = "pole").animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing), RepeatMode.Restart),
            label = "pole-phase",
        )
    } else {
        remember { mutableFloatStateOf(0f) }
    }

    Box(modifier.fillMaxSize().background(NavalhaColors.Paper)) {
        Column(Modifier.fillMaxSize().safeDrawingPadding()) {
            PoleStripe(height = 22.dp, phase = phase)
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
                Column(Modifier.widthIn(max = 460.dp).fillMaxSize().padding(horizontal = 28.dp, vertical = 28.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Nº 01 · DESDE 2026", style = MaterialTheme.typography.labelSmall, color = NavalhaColors.InkSoft, modifier = Modifier.weight(1f))
                        Text("BARBEARIA", style = MaterialTheme.typography.labelSmall, color = NavalhaColors.Red)
                    }
                    HorizontalDivider(Modifier.padding(top = 8.dp), thickness = 2.dp, color = NavalhaColors.Ink)
                    Spacer(Modifier.weight(0.6f))
                    Row(verticalAlignment = Alignment.Bottom) {
                        Reveal(0, Modifier.weight(1f)) {
                            Column {
                                Text("Navalha.", style = MaterialTheme.typography.displayLarge, color = NavalhaColors.Ink)
                                Text(
                                    buildAnnotatedString {
                                        append("Corte, barba e ")
                                        withStyle(SpanStyle(color = NavalhaColors.Red)) { append("hora marcada") }
                                        append(". Sem fila, sem enrolação.")
                                    },
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = NavalhaColors.Ink,
                                    modifier = Modifier.padding(top = 12.dp),
                                )
                            }
                        }
                        NavalhaLogo(Modifier.size(width = 56.dp, height = 112.dp).padding(start = 12.dp), phase = phase)
                    }
                    Spacer(Modifier.weight(1f))
                    Reveal(2) {
                        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            PillButton("Agendar agora", onClick = onBookNow, modifier = Modifier.fillMaxWidth())
                            PillButton("Entrar", onClick = onLogin, outlined = true, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    HorizontalDivider(thickness = 2.dp, color = NavalhaColors.Ink)
                    Text("TER–SÁB · 9H ÀS 19H", style = MaterialTheme.typography.labelSmall, color = NavalhaColors.InkSoft, modifier = Modifier.padding(top = 8.dp))
                }
            }
        }
    }
}
