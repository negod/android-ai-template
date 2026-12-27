package com.example.template.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class InMemoryGreetingRepositoryTest {
    @Test
    fun `includes the app name in its greeting`() = runTest {
        val repository = InMemoryGreetingRepository("Sample")

        assertEquals("Sample is ready.", repository.getGreeting().message)
    }
}
