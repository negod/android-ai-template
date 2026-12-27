package com.example.template.domain

fun interface GreetingRepository {
    suspend fun getGreeting(): Greeting
}
