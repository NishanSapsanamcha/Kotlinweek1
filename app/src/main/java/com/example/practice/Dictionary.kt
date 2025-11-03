package com.example.practice

fun main() {

    val dictionary = mapOf(
        "apple" to "A sweet fruit that grows on trees",
        "computer" to "An electronic device used for processing data",
        "kotlin" to "A modern programming language used for Android development",
        "school" to "A place where students come to learn",
        "teacher" to "A person who teaches students"
    )

    print("Enter a word: ")
    val word = readLine()?.lowercase()

    if (dictionary.containsKey(word)) {
        println("Meaning: ${dictionary[word]}")
    } else {
        println("Sorry, the word is not found in the dictionary.")
    }
}
