package org.example

fun main () {


    val shoppingList = mutableListOf("Processors", "RAM", "RTX 3090", "SSD", "Motherboard")

    /* for (item in shoppingList){
        println(item)
        if(item == "SSD") {
            shoppingList.removeLast()
            break
        } */

    println(shoppingList.size)

    for (index in 0 until 4)
    {
        println("item ${shoppingList[index]} is at index $index ")
    }
}