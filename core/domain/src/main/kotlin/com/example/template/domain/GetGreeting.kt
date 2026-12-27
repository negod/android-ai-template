package com.example.template.domain

class GetGreeting(private val repository: GreetingRepository) {
    suspend operator fun invoke(): Greeting = repository.getGreeting()
}
