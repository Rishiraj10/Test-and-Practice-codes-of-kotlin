package org.example



data class CoffeeDetails(
        val name: String,
        val size: String,
        val sugarAmount:Int
        )
fun main () {

    askCoffeeDetails()
    //val coffeeForMikey = CoffeeDetails("Mikey","xxl" , 0)

}

fun askCoffeeDetails(){
    println("Who is this coffee for?")
    val name = readln()
    println("What size of cup, you want?")
    val size = readln()
    println("How much sugar , do you want?")
    val sugarAmount = readln().toInt()

    val coffeeDetailsObj = CoffeeDetails(name, size,sugarAmount)
    makeCoffee(coffeeDetailsObj)

}

fun makeCoffee(coffeeDetails: CoffeeDetails){
    when(coffeeDetails.sugarAmount) {
        1 -> {
            println("Coffee with ${coffeeDetails.sugarAmount} spoon of sugar for ${coffeeDetails.name} ")
        }
        0 -> {
            println("Coffee with no sugar for ${coffeeDetails.name}")
        } else -> {
            println("Coffee with ${coffeeDetails.sugarAmount} spoons of sugar for ${coffeeDetails.name}")
        }
    }
}