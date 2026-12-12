package com.navalha.navigation

import com.navalha.core.designsystem.art.Avatar
import com.navalha.core.designsystem.art.CatalogArt
import com.navalha.core.designsystem.component.PoleStripe
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable
fun NavalhaDrawer(userName: String, current: AppDestination, onSelect: (AppDestination) -> Unit, onSignOut: () -> Unit) {
    ModalDrawerSheet(
        drawerContainerColor = NavalhaColors.Paper,
        drawerShape = RectangleShape,
        modifier = Modifier.width(300.dp).border(2.dp, NavalhaColors.Ink),
    ) {
        PoleStripe(height = 18.dp)
        Column(Modifier.fillMaxHeight().padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Avatar(CatalogArt.clientLook, size = 64.dp)
                Column(Modifier.padding(start = 14.dp)) {
                    Text(userName, style = MaterialTheme.typography.headlineSmall, color = NavalhaColors.Ink)
                    Text("CLIENTE NAVALHA", style = MaterialTheme.typography.labelSmall, color = NavalhaColors.Red)
                }
            }
            HorizontalDivider(Modifier.padding(vertical = 20.dp), thickness = 2.dp, color = NavalhaColors.Ink)
            AppDestination.entries.forEachIndexed { index, destination ->
                DrawerRow(index + 1, destination.label, selected = destination == current, onClick = { onSelect(destination) })
            }
            Spacer(Modifier.weight(1f))
            Text(
                "SAIR",
                style = MaterialTheme.typography.labelLarge,
                color = NavalhaColors.Red,
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(selected = false, role = Role.Button, onClick = onSignOut)
                    .padding(vertical = 14.dp),
            )
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun DrawerRow(number: Int, label: String, selected: Boolean, onClick: () -> Unit) {
    val fill = if (selected) NavalhaColors.Ink else NavalhaColors.Paper
    val text = if (selected) NavalhaColors.OnInk else NavalhaColors.Ink
    Row(
        Modifier
            .fillMaxWidth()
            .background(fill)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(number.toString().padStart(2, '0'), style = MaterialTheme.typography.labelMedium, color = if (selected) NavalhaColors.Red else NavalhaColors.InkSoft)
        Text(label, style = MaterialTheme.typography.titleMedium, color = text, modifier = Modifier.padding(start = 14.dp))
    }
}
