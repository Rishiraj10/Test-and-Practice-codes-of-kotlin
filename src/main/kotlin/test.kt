package org.example

fun main () {

    println(" Rock, Paper or Scissors? Enter your choice!")
    print("Enter your choice = ")
    var playerChoice = readln().trim()

    playerChoice= when (playerChoice.lowercase()) {
        "rock" -> "Rock"
        "paper" -> "Paper"
        "scissors" -> "Scissors"
        else -> {
            println("Invaild Choice! Please enter Rock, Paper, or Scissors.")
            return
        }
    }

    val randomNumber = (1..3).random()
    val computerChoice = when (randomNumber) {
        1 -> "Rock"
        2 -> "Paper"
        else -> "Scissors"
    }
    println("Bot's choice : $computerChoice")
    val winner = when {
        playerChoice == computerChoice -> "Tie"
        playerChoice == "Rock" && computerChoice == "Scissors" -> "Player"
        playerChoice == "Paper" && computerChoice == "Rock" -> "Player"
        playerChoice == "Scissors" && computerChoice == "Paper" -> "Player"
        else -> "Computer"

    }
    when (winner){
        "Tie" -> {
            println("It's an Tie !!")
        }
        else -> {
            println("$winner, Won !!")
        }
    }
}
