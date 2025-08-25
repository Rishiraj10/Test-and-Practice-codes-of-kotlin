package org.example

fun main(){

    //Immutable List - you can not add items after the initilization
    //val shoppingList = listOf("Processors", "RAM", "Graphics Card", "SSD")

    //Mutable List - you can add items later and modify
    val shoppingList = mutableListOf("Processors", "RAM", "RTX 3090", "SSD")

    //adding items to list
    shoppingList.add("Cooling System")
    shoppingList.remove("RTX 3090")
    shoppingList.add("RTX 4090")
    println(shoppingList)

    shoppingList.removeAt(4)
    println(shoppingList)
    shoppingList.removeAt(1)
    println(shoppingList)
    shoppingList.add(2,"32GB Ddr6")
    println(shoppingList)
    println(shoppingList[2])

    shoppingList.set(3, "Liquid Cooling System")
    println(shoppingList)

    val hasMemory =  shoppingList.contains("SSD")

    if (hasMemory) {
        println("SSD is Available")
    } else {
        println("SSD is not available")
    }

}