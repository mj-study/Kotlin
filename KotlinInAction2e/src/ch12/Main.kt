package ch12

import kotlinx.serialization.serializer

fun main() {
    val person = Person("Alice", 29)
    println(Person.serializer())
}