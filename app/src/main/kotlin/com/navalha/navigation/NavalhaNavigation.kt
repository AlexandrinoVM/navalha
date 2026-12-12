package com.navalha.navigation

import com.navalha.core.designsystem.motion.NavalhaMotion
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.feature.appointments.state.AppointmentsActions
import com.navalha.feature.appointments.view.AppointmentsScreen
import com.navalha.feature.appointments.viewmodel.AppointmentsViewModel
import com.navalha.feature.booking.state.BookingActions
import com.navalha.feature.booking.view.BookingScreen
import com.navalha.feature.booking.viewmodel.BookingViewModel
import com.navalha.feature.hub.state.HubActions
import com.navalha.feature.hub.view.HubScreen
import com.navalha.feature.hub.viewmodel.HubViewModel
import com.navalha.feature.welcome.view.WelcomeScreen
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch

@Composable
fun NavalhaNavigation(hub: HubViewModel, booking: BookingViewModel, appointments: AppointmentsViewModel, userName: String) {
    var signedIn by rememberSaveable { mutableStateOf(false) }
    var current by rememberSaveable { mutableStateOf(AppDestination.HOME) }
    val animate = NavalhaMotion.enabled()

    AnimatedContent(
        targetState = signedIn,
        transitionSpec = {
            if (animate) (fadeIn(tween(380)) + slideInVertically(tween(380)) { it / 12 }) togetherWith fadeOut(tween(200))
            else fadeIn(tween(0)) togetherWith fadeOut(tween(0))
        },
        label = "session",
    ) { inside ->
        if (!inside) {
            WelcomeScreen(
                onBookNow = {
                    booking.startOver()
                    current = AppDestination.BOOK
                    signedIn = true
                },
                onLogin = {
                    current = AppDestination.HOME
                    signedIn = true
                },
            )
        } else {
            SignedInShell(
                current = current,
                onNavigate = { current = it },
                onSignOut = { signedIn = false },
                hub = hub,
                booking = booking,
                appointments = appointments,
                userName = userName,
            )
        }
    }
}

@Composable
private fun SignedInShell(
    current: AppDestination,
    onNavigate: (AppDestination) -> Unit,
    onSignOut: () -> Unit,
    hub: HubViewModel,
    booking: BookingViewModel,
    appointments: AppointmentsViewModel,
    userName: String,
) {
    val drawer = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val animate = NavalhaMotion.enabled()
    val openMenu: () -> Unit = { scope.launch { drawer.open() } }
    val go: (AppDestination) -> Unit = { destination ->
        if (destination == AppDestination.BOOK && booking.state.value.confirmed != null) booking.startOver()
        onNavigate(destination)
        scope.launch { drawer.close() }
    }

    LaunchedEffect(current) {
        when (current) {
            AppDestination.HOME -> hub.refresh()
            AppDestination.APPOINTMENTS -> appointments.refresh()
            AppDestination.BOOK -> Unit
        }
    }
    BackHandler(enabled = drawer.isOpen) { scope.launch { drawer.close() } }
    BackHandler(enabled = !drawer.isOpen && current != AppDestination.HOME && booking.state.value.step.ordinal == 0) { go(AppDestination.HOME) }

    ModalNavigationDrawer(
        drawerState = drawer,
        drawerContent = {
            NavalhaDrawer(userName, current, onSelect = go, onSignOut = {
                scope.launch { drawer.close() }
                onSignOut()
            })
        },
    ) {
        Box(Modifier.fillMaxSize().background(NavalhaColors.Paper).safeDrawingPadding()) {
            AnimatedContent(
                targetState = current,
                transitionSpec = {
                    if (animate) {
                        (fadeIn(tween(260, delayMillis = 60)) + scaleIn(tween(260, delayMillis = 60), initialScale = 0.98f)) togetherWith fadeOut(tween(120))
                    } else {
                        fadeIn(tween(0)) togetherWith fadeOut(tween(0))
                    }
                },
                label = "screen",
            ) { destination ->
                when (destination) {
                    AppDestination.HOME -> {
                        val state by hub.state.collectAsState()
                        HubScreen(
                            state = state,
                            actions = HubActions(
                                onMenu = openMenu,
                                onQueryChange = hub::onQueryChange,
                                onShowMore = hub::showMore,
                                onBookService = { service ->
                                    booking.startWith(service)
                                    onNavigate(AppDestination.BOOK)
                                },
                                onOpenAppointments = { go(AppDestination.APPOINTMENTS) },
                            ),
                        )
                    }
                    AppDestination.BOOK -> {
                        val state by booking.state.collectAsState()
                        BookingScreen(
                            state = state,
                            actions = BookingActions(
                                onMenu = openMenu,
                                onSelectCategory = booking::selectCategory,
                                onSelectService = booking::selectService,
                                onSelectBarber = booking::selectBarber,
                                onSelectDay = booking::selectDay,
                                onSelectSlot = booking::selectSlot,
                                onNameChange = booking::onNameChange,
                                onNext = booking::next,
                                onBack = booking::back,
                                onStartOver = booking::startOver,
                                onSeeAppointments = {
                                    booking.startOver()
                                    go(AppDestination.APPOINTMENTS)
                                },
                            ),
                        )
                    }
                    AppDestination.APPOINTMENTS -> {
                        val state by appointments.state.collectAsState()
                        AppointmentsScreen(
                            state = state,
                            actions = AppointmentsActions(
                                onMenu = openMenu,
                                onAskCancel = appointments::askCancel,
                                onDismissCancel = appointments::dismissCancel,
                                onConfirmCancel = appointments::confirmCancel,
                                onMessageShown = appointments::messageShown,
                                onBook = { go(AppDestination.BOOK) },
                            ),
                        )
                    }
                }
            }
        }
    }
}
