package com.example.projectpractice.Screens

import android.R
import android.util.Log
import android.widget.ImageView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import coil.compose.AsyncImage
import coil.request.ImageRequest
import coil.size.Size
import com.bumptech.glide.Glide

@Composable
fun UserAvatar(
    name : String,
    imageUrl : String?,
    size : Dp = 100.dp
 ){
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color.Gray)
            .wrapContentSize(Alignment.Center)

    ){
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
        else{
            val initials = name.firstOrNull()?.toString()?.uppercase() ?: "?"

            Text(
                text = initials,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

    }
}









@Preview(showSystemUi = true)
@Composable
fun PreviewAvatars() {
    androidx.compose.foundation.layout.Row {
        // Test 1: Real URL (Will show image if internet works, or placeholder)
        UserAvatar(name = "Elon Musk", imageUrl = "https://some-url.com/elon.jpg")

        // Test 2: Null URL (Should show 'A' for Ankit)
       // UserAvatar(name = "Ankit", imageUrl = null)
    }
}