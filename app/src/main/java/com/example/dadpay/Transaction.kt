package com.example.dadpay

data class Transaction(
    val name: String,
    val date: String,
    val amount: Double,
    val isCredit: Boolean
)

val sampleTransactions = listOf(
    Transaction(
        name = "Salary",
        date = "28 Nov 2026",
        amount = 25000.0,
        isCredit = true
    ),
    Transaction(
        name = "Shopping",
        date = "27 Nov 2026",
        amount = 1500.0,
        isCredit = false
    ),
    Transaction(
        name = "Electricity Bill",
        date = "26 Nov 2026",
        amount = 1200.0,
        isCredit = false
    ),
    Transaction(
        name = "Cashback",
        date = "25 Nov 2026",
        amount = 250.0,
        isCredit = true
    )
)
