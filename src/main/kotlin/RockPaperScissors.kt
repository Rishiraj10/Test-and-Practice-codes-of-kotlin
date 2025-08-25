package org.example

fun main () {

    println("Rock , Paper or Scissors? Enter Your Choice")
    print("ENTER = ")

    var playerChoice = readln().trim().lowercase()


        playerChoice == when (playerChoice){
            "rock" -> "Rock"
            "paper" -> "Paper"
            "scissors" -> "Scissors"
            else -> {
                println("You have entered '$playerChoice' and it`s invalid value , Please choose correct options (Rock/Paper/Scissors)")
                return
            }
        }

    val randomNumber = (1..3).random()

    val computerChoice = when (randomNumber) {
        1 -> "Rock"
        2 -> "Paper"
        else -> "Scissors"
    }
    println("Player choice is $playerChoice")
    println("Computer choice is $computerChoice")
    val winner = when {
        playerChoice == computerChoice -> "Tie"
        playerChoice == "Paper" && computerChoice == "Rock" -> "Player"
        playerChoice == "Scissors" && computerChoice == "Paper" -> "Player"
        playerChoice == "Rock" && computerChoice == "Scissors" -> "Player"
        else -> "Computer"
    }
    when (winner) {
        "Tie" -> println("It`s Tie !!")
        else -> println("$winner , Won !!")
    }

    }
