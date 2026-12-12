package com.navalha

import com.navalha.core.designsystem.theme.NavalhaTheme
import com.navalha.feature.appointments.viewmodel.AppointmentsViewModel
import com.navalha.feature.booking.viewmodel.BookingViewModel
import com.navalha.feature.hub.viewmodel.HubViewModel
import com.navalha.navigation.NavalhaNavigation
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

class MainActivity : ComponentActivity() {
    private val container by lazy { (application as NavalhaApplication).container }

    private val hubViewModel: HubViewModel by viewModels {
        viewModelFactory { initializer { HubViewModel(container.listAppointments, container.listServices, container.displayName) } }
    }

    private val bookingViewModel: BookingViewModel by viewModels {
        viewModelFactory {
            initializer {
                BookingViewModel(
                    container.listServices,
                    container.listBarbers,
                    container.listBookableDays,
                    container.listAvailableSlots,
                    container.bookAppointment,
                    container.defaultClientName,
                )
            }
        }
    }

    private val appointmentsViewModel: AppointmentsViewModel by viewModels {
        viewModelFactory { initializer { AppointmentsViewModel(container.listAppointments, container.cancelAppointment) } }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
        )
        setContent {
            NavalhaTheme {
                NavalhaNavigation(hubViewModel, bookingViewModel, appointmentsViewModel, container.displayName)
            }
        }
    }
}
