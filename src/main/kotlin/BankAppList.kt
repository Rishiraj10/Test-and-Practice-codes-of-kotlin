package org.example


class BankAccount (

    var accountHolder: String,
    var balance: Double
) {
    private val transactionHistory = mutableListOf<String>()

    fun deposit(amount: Double){
        balance += amount
        transactionHistory.add("$accountHolder deposited $$amount")
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            //we can withdraw money
            balance -= amount
            transactionHistory.add("$accountHolder deposited $$amount")
        } else {
            //we cannot withdraw money
            println("You don't have sufficient fund to withdraw")
        }
    }

    fun displayTransactionHistory(){
        println("Transaction history for $accountHolder")
        for(transaction in transactionHistory){
            println(transaction)
        }
    }
}

fun main () {

    val mikeyBankAccount = BankAccount("Mikey", 5050.00)
    mikeyBankAccount.deposit(200.00)
    mikeyBankAccount.displayTransactionHistory()
}