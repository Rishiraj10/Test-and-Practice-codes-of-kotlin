package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
   println("Enter Your Age as a whole number = ")
    var age = readln().toInt()
    if (age >= 18 && age < 40 ) {
        println("You can go club")
    }  else if (age < 18 && age >= 1 ) {
        println("Your are too young to go club")
    }
    else if(age>= 40){
        println("You are too old to go club")
    } else {
        println("INVAILD 404")
    }
}