package org.example

import kotlin.math.max
import kotlin.math.min

fun main() {


    print("Enter First Number: ")
    var num1 = readln().toInt()

    var fNum1 = num1.toFloat()

    print("Enter Second Number: ")
    var num2 = readln().toInt()

    var fNum2 = num2.toFloat()


    val myAdd = add(num1, num2)
    val mySubs = subs(num1, num2)
    val myMulti = multi(num1, num2)
    val myDivide = divide(num1, num2)
    val myPercent = percent(fNum1, fNum2)

    var isValid: Boolean = false
    var attempts = 0
    var maxAttempt = 3
    var operator: String

        while (!isValid && attempts < maxAttempt) {
            print("Enter Your Arithmetic Operator: ")
            operator = readln()
            attempts++
            when (operator) {
                "+" -> {
                    println("Result = $myAdd")
                    isValid = true
                }

                "-" -> {
                    println("Result = $mySubs")
                    isValid = true
                }

                "*" -> {
                    println("Result = $myMulti")
                    isValid = true
                }

                "/" -> {
                    println("Result = $myDivide")
                    isValid = true
                }

                "%" -> {
                    println("Result = $myPercent")
                    isValid = true
                }

                else -> println("Invalid Input !!, You have left ${maxAttempt-attempts} attempts")

            }


        }
              if (!isValid) {
                  println("Please try again later !!")
              }
    }


fun add(number1:Int,number2:Int):Int {

    val result = (number1+number2)
    return result

}

fun subs(number1:Int,number2:Int):Int {

    val result = (number1-number2)
    return result

}
fun multi(number1:Int,number2:Int):Int {

    val result = (number1*number2)
    return result

}
fun divide(number1:Int,number2:Int):Int {

    val result = (number1/number2)
    return result

}
fun percent(number1: Float , number2: Float):Float {

    val result = (number1/number2) * 100
    return result

}