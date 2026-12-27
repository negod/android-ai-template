package com.example.template.data

import com.example.template.domain.Greeting
import com.example.template.domain.GreetingRepository

class InMemoryGreetingRepository(private val appName: String) : GreetingRepository {
    override suspend fun getGreeting(): Greeting = Greeting("$appName is ready.")
}
