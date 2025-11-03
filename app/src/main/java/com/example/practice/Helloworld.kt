package com.example.practice

fun main() {
    var greeting: String = "  Welcome to Kotlin Programming  "
    var college: String = "Softwarica College"

    println("Original greeting: '$greeting'")
    println("Trimmed: '${greeting.trim()}'")

    // Length of string
    val length = greeting.length
    println("Length: $length")

    // Check empty
    println("Is empty? ${greeting.isEmpty()}")
    println("Is blank? ${greeting.isBlank()}")

    // Uppercase & lowercase
    println("Uppercase: ${greeting.uppercase()}")
    println("Lowercase: ${greeting.lowercase()}")

    // Compare strings
    val equalCheck = college.equals("Softwarica College")
    println("Equals check: $equalCheck")

    // Access character by index
    println("Character at index 5: ${greeting[5]}")

    // Substring
    println("Substring (11–17): ${greeting.substring(11, 17)}")

    // String concatenation
    println(greeting.trim().plus(" - Let's learn Kotlin!"))
}
