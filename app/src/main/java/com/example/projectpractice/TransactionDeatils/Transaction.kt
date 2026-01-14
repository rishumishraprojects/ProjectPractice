package com.example.projectpractice.TransactionDeatils

data class Transaction(
    val id: Int,
    val name: String,
    val time: String,
    val amount: String,
    val status: String, // "SUCCESS", "FAILED", "PENDING"
    val imageUrl: String? = null // Optional image
)
