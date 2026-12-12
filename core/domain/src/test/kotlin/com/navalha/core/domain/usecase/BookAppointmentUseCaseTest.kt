package com.navalha.core.domain.usecase

import com.navalha.core.data.store.InMemoryAppointmentStore
import com.navalha.core.data.store.InMemoryCatalogStore
import com.navalha.core.domain.error.BookingErrors
import java.time.Clock
import java.time.LocalDateTime
import java.time.ZoneOffset
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BookAppointmentUseCaseTest {
    private val clock = Clock.fixed(LocalDateTime.of(2026, 11, 2, 12, 0).toInstant(ZoneOffset.UTC), ZoneOffset.UTC)
    private val store = InMemoryAppointmentStore()
    private val book = BookAppointmentUseCase(InMemoryCatalogStore(), store, clock)
    private val tuesdayTen = LocalDateTime.of(2026, 11, 3, 10, 0)

    @Test
    fun booksFreeSlot() = runBlocking {
        val appointment = book.execute(" Ana ", "corte", "rafa", tuesdayTen).getOrThrow()
        assertEquals("Ana", appointment.clientName)
        assertEquals(1, store.all().size)
    }

    @Test
    fun rejectsSameBarberSameTime() = runBlocking {
        book.execute("Ana", "corte", "rafa", tuesdayTen)
        val second = book.execute("Bia", "barba", "rafa", tuesdayTen)
        assertEquals(BookingErrors.SLOT_TAKEN, second.exceptionOrNull()?.message)
    }

    @Test
    fun otherBarberSameTimeIsFine() = runBlocking {
        book.execute("Ana", "corte", "rafa", tuesdayTen)
        assertTrue(book.execute("Bia", "barba", "ze", tuesdayTen).isSuccess)
    }

    @Test
    fun requiresName() = runBlocking {
        assertEquals(BookingErrors.NAME_REQUIRED, book.execute(" ", "corte", "rafa", tuesdayTen).exceptionOrNull()?.message)
    }

    @Test
    fun rejectsClosedDay() = runBlocking {
        val sunday = LocalDateTime.of(2026, 11, 8, 10, 0)
        assertEquals(BookingErrors.SHOP_CLOSED, book.execute("Ana", "corte", "rafa", sunday).exceptionOrNull()?.message)
    }
}
