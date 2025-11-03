package com.example.practice

fun main() {
    // Array Declaration
    var numbers = arrayOf(10, 20, 30, 40, 50)

    // Print all elements
    println("Array elements:")
    for (num in numbers) {
        println(num)
    }

    // Access element by index
    println("Element at index 2: ${numbers[2]}")

    // Update array value
    numbers[1] = 200
    println("Updated value at index 1: ${numbers[1]}")

    // Array Size
    println("Array size: ${numbers.size}")

    // Check element
    println("Contains 30? ${numbers.contains(30)}")

    // First & last element
    println("First element: ${numbers.first()}")
    println("Last element: ${numbers.last()}")
}
