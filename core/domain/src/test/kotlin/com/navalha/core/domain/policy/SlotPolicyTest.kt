package com.navalha.core.domain.policy

import com.navalha.core.model.appointment.Appointment
import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService
import java.time.LocalDate
import java.time.LocalDateTime
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SlotPolicyTest {
    private val tuesday = LocalDate.of(2026, 11, 3)
    private val monday = LocalDate.of(2026, 11, 2)
    private val earlier = tuesday.minusDays(1).atTime(12, 0)
    private val barber = Barber("rafa", "Rafael Souza", "Degradê")
    private val cut = BarberService("corte", "Corte", "", 30, 4500)

    @Test
    fun slotsCoverOpeningHoursInThirtyMinuteSteps() {
        val slots = SlotPolicy.slots(tuesday, 30, emptyList(), earlier)
        assertEquals(tuesday.atTime(9, 0), slots.first().start)
        assertEquals(tuesday.atTime(18, 30), slots.last().start)
        assertEquals(20, slots.size)
        assertTrue(slots.all { it.available })
    }

    @Test
    fun longServiceDoesNotRunPastClosing() {
        val slots = SlotPolicy.slots(tuesday, 60, emptyList(), earlier)
        assertEquals(tuesday.atTime(18, 0), slots.last().start)
    }

    @Test
    fun closedDayHasNoSlots() {
        assertTrue(SlotPolicy.slots(monday, 30, emptyList(), earlier).isEmpty())
    }

    @Test
    fun overlappingSlotsAreUnavailable() {
        val booked = listOf(Appointment(1, "Ana", cut, barber, tuesday.atTime(10, 0)))
        val slots = SlotPolicy.slots(tuesday, 60, booked, earlier).associateBy { it.start.toLocalTime().toString() }
        assertFalse(slots.getValue("09:30").available)
        assertFalse(slots.getValue("10:00").available)
        assertTrue(slots.getValue("10:30").available)
        assertTrue(slots.getValue("09:00").available)
    }

    @Test
    fun pastSlotsAreUnavailable() {
        val now = LocalDateTime.of(tuesday, java.time.LocalTime.of(14, 10))
        val slots = SlotPolicy.slots(tuesday, 30, emptyList(), now).associateBy { it.start.toLocalTime().toString() }
        assertFalse(slots.getValue("14:00").available)
        assertTrue(slots.getValue("14:30").available)
    }
}
