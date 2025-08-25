package com.example.test

fun main() {
    println("Rock, Paper, or Scissors? Enter your choice!")
    println("You can enter: rock (or 1), paper (or 2), scissors (or 3)")
    print("Enter your choice = ")
    val playerInput = readln().trim().lowercase()

    val playerChoice: String = if (playerInput == "rock" || playerInput == "1") {
        "Rock"
    } else if (playerInput == "paper" || playerInput == "2") {
        "Paper"
    } else if (playerInput == "scissors" || playerInput == "3") {
        "Scissors"
    } else {
        println("Invalid Choice! Please enter Rock/1, Paper/2, or Scissors/3.")
        return  // Exit if invalid
    }

    val randomNumber = (1..3).random()
    val computerChoice = if (randomNumber == 1) {
        "Rock"
    } else if (randomNumber == 2) {
        "Paper"
    } else {
        "Scissors"
    }

    println("Bot's choice: $computerChoice")

    val winner = if (playerChoice == computerChoice) {
        "Tie"
    } else if (
        (playerChoice == "Rock" && computerChoice == "Scissors") ||
        (playerChoice == "Paper" && computerChoice == "Rock") ||
        (playerChoice == "Scissors" && computerChoice == "Paper")
    ) {
        "Player"
    } else {
        "Computer"
    }

    if (winner == "Tie") {
        println("It's a Tie!!")
    } else {
        println("$winner Won!!")
    }
}