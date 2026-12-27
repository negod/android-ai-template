package com.example.template.domain

@JvmInline
value class Greeting(val message: String) {
    init {
        require(message.isNotBlank()) { "Greeting message must not be blank." }
    }
}
