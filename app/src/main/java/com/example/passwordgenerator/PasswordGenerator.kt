package com.example.passwordgenerator

import kotlin.random.Random

object PasswordGenerator {

    private const val LOWERCASE = "abcdefghijklmnopqrstuvwxyz"
    private const val UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    private const val DIGITS = "0123456789"
    private const val SYMBOLS = "!@#$%&*()_+-=[]{}|;:',.<>?"
    private const val ALL_CHARS = LOWERCASE + UPPERCASE + DIGITS + SYMBOLS

    fun generate(length: Int): String {
        if (length <= 0) return ""
        return (1..length)
            .map { ALL_CHARS[Random.nextInt(ALL_CHARS.length)] }
            .joinToString("")
    }
}
