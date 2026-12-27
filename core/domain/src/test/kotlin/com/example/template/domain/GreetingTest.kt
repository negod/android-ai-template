package com.example.template.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class GreetingTest {
    @Test
    fun `keeps a valid message`() {
        assertEquals("Hello", Greeting("Hello").message)
    }

    @Test
    fun `rejects a blank message`() {
        assertThrows(IllegalArgumentException::class.java) {
            Greeting("  ")
        }
    }
}
