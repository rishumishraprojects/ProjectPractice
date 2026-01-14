package com.example.projectpractice.Screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun StatusBadge(status : String) {


    val backgroundColor = when (status) {
        "SUCCESS" -> Color(0xFF4CAF50) // Green
        "PENDING" -> Color(0xFFFFC107) // Amber/Yellow
        "FAILED" -> Color(0xFFF44336)  // Red
        else -> Color.Gray
    }

    val textColor = when(status) {
        "PENDING" -> Color.Black
        else -> Color.White
    }

    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.padding(8.dp)
    ){

        Text(
            text = status,
            color = textColor,
            fontSize = 16.sp,
            modifier = Modifier.padding(4.dp,8.dp)
        )


    }

}


@Preview(showBackground = true)
@Composable
fun PreviewBadges() {
    // Let's create a Column to see all states at once
    androidx.compose.foundation.layout.Column {
        StatusBadge(status = "SUCCESS")
        StatusBadge(status = "PENDING")
        StatusBadge(status = "FAILED")
    }
}