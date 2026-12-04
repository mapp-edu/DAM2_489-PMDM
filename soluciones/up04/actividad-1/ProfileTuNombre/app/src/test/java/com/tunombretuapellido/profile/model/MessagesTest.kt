package com.tunombretuapellido.profile.model

import org.junit.Assert.assertEquals
import org.junit.Test

class MessagesTest {

    @Test
    fun badgeShowsTheNumberUpTo99() {
        assertEquals("0", Messages.badgeText(0))
        assertEquals("7", Messages.badgeText(7))
        assertEquals("99", Messages.badgeText(99))
    }

    @Test
    fun badgeShows99PlusFrom100() {
        assertEquals("99+", Messages.badgeText(100))
        assertEquals("99+", Messages.badgeText(5000))
    }

    @Test
    fun incrementAddsOneWithoutOverflow() {
        assertEquals(4, Messages.increment(3))
        assertEquals(Int.MAX_VALUE, Messages.increment(Int.MAX_VALUE))
    }
}
