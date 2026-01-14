package com.example.projectpractice.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Preview
@Composable
fun TestImageLoading() {
    Column {
        // Test basic image loading
        AsyncImage(
            model = "https://picsum.photos/200",
            contentDescription = "Test",
            modifier = Modifier.size(100.dp)
        )

        // Test your avatar
        MinimalUserAvatar(
            name = "Test",
            imageUrl = "https://picsum.photos/200"
        )
    }
}

@Composable
fun MinimalUserAvatar(
    name: String,
    imageUrl: String?,
    size: Dp = 100.dp
) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color.LightGray)
            .wrapContentSize(Alignment.Center)
    ) {
        if (!imageUrl.isNullOrBlank()) {
            // Direct approach - often works best
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
            )
        }
    }
}