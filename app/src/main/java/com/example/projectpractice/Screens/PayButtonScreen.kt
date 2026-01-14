package com.example.projectpractice.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.tooling.ComposeToolingApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Preview(showBackground = true)
@Composable
fun PayButtonText(){

    var amount by remember { mutableStateOf("") }

    val isButtonEnabled = amount.isNotEmpty()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp,30.dp)
    ) {
        OutlinedTextField(
            label = { Text("Enter Amount") },
            value = amount,
            onValueChange = { if (it.all { char -> char.isDigit() }) amount = it },
            modifier = Modifier.padding(16.dp),
            leadingIcon = { Text("₹") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )

        Spacer(modifier = Modifier.padding(10.dp))

        Button(
            onClick = { println("Payment Processing: $amount")},
            modifier = Modifier.padding(16.dp)
                .fillMaxWidth(),
            enabled = isButtonEnabled
        ){
            Text(text = "Pay ₹$amount")
        }
    }
}