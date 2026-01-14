package com.example.projectpractice.Screens

import android.view.SurfaceControl
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun TransactionList(){

    LazyColumn(
        modifier = Modifier.fillMaxWidth()
    ){
        items(100){ it->

            TransactionItem(number = it + 1)
        }

    }



}

@Composable
fun TransactionItem(number: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp, 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Text(
            text = "Transaction $number",
            modifier = Modifier.padding(16.dp),
            fontSize = 18.sp,
            color = Color.Black
        )

    }
}