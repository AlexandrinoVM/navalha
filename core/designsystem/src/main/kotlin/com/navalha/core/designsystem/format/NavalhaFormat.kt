package com.navalha.core.designsystem.format

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

object NavalhaFormat {
    private val ptBr = Locale.forLanguageTag("pt-BR")
    private val time = DateTimeFormatter.ofPattern("HH:mm")
    private val dayMonth = DateTimeFormatter.ofPattern("d 'de' MMMM", ptBr)

    fun money(cents: Int): String {
        val reais = cents / 100
        val rest = cents % 100
        return if (rest == 0) "R$ $reais" else "R$ $reais,${rest.toString().padStart(2, '0')}"
    }

    fun duration(minutes: Int): String = when {
        minutes < 60 -> "$minutes min"
        minutes % 60 == 0 -> "${minutes / 60} h"
        else -> "${minutes / 60} h ${minutes % 60} min"
    }

    fun time(dateTime: LocalDateTime): String = dateTime.format(time)

    fun weekdayShort(date: LocalDate): String =
        date.dayOfWeek.getDisplayName(TextStyle.SHORT, ptBr).removeSuffix(".").uppercase(ptBr)

    fun weekdayLong(date: LocalDate): String =
        date.dayOfWeek.getDisplayName(TextStyle.FULL, ptBr).replaceFirstChar { it.titlecase(ptBr) }

    fun dayMonth(date: LocalDate): String = date.format(dayMonth)

    fun relativeDay(date: LocalDate, today: LocalDate = LocalDate.now()): String = when (date) {
        today -> "Hoje"
        today.plusDays(1) -> "Amanhã"
        else -> weekdayLong(date)
    }
}
