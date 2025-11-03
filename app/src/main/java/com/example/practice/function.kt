package com.example.practice

fun choose(option: Int) {
    when(option) {
        1 -> println("You selected Start")
        2 -> println("You selected Settings")
        3 -> println("You selected Exit")
        else -> println("Invalid option")
    }
}

fun main() {
    choose(2)
}
