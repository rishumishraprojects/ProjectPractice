package com.example.projectpractice.Screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MoneyInput() {
    // 1. State: Holds only the numbers (e.g., "500")
    var amount by remember { mutableStateOf("") }

    OutlinedTextField(
        value = amount,
        onValueChange = { newText ->
            // Logic: Only allow numeric characters (No letters, no special chars)
            if (newText.all { it.isDigit() }) {
                amount = newText
            }
        },
        label = { Text("Enter Amount") }, // The small label at the top

        // 2. The Magic: Adds the ₹ symbol visually
        leadingIcon = {
            Text(
                text = "₹",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        },

        // 3. The Keyboard: Forces the Number Pad to open
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),

        modifier = Modifier.padding(16.dp)
    )
}