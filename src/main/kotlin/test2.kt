package org.example

fun main(){

// Creating Object/Instance of class Dog
val dogObj = Dog("Daisy","Dwarf", 1 )

    println("${dogObj.name} is ${dogObj.breed} and ${dogObj.age} years old")
    println("A year passed")
    dogObj.age = 2
    println("${dogObj.name} is ${dogObj.breed} and ${dogObj.age} years old")

}