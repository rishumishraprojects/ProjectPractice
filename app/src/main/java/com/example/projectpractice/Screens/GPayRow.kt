import android.R.attr.onClick
import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion.End
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.projectpractice.TransactionDeatils.Transaction
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay

@Preview(showSystemUi = true)
@Composable
fun PaymentItem() {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp) // Added padding to the whole row
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically // Centers items vertically
        ) {

            // 1. Fixed Avatar
            Avatar("Rishu Mishra", null)

            Spacer(modifier = Modifier.width(26.dp)) // Use width for horizontal spacing

            // 2. THE FIX: weight(1f)
            // This pushes the Status column to the far right
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Rishu Mishra",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Black
                )
                Text(
                    text = "10:00 A.M.",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            // 3. Status Component
            StatusComponent("SUCCESS", "500")
        }
    }
}

@Composable
fun Avatar(name: String, imageUrl: String?) {
    // We use a Box to ensure the shape and centering works for BOTH image and text
    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(CircleShape)
            .background(Color.LightGray), // Background for the initials
        contentAlignment = Alignment.Center
    ) {
        if (!imageUrl.isNullOrBlank()) {
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Text(
                text = name.firstOrNull()?.toString()?.uppercase() ?: "?",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun StatusComponent(status: String, amount: String) {
    // Simple logic for color
    val statusColor = when (status) {
        "SUCCESS" -> Color(0xFF4CAF50) // Green
        "FAILED" -> Color.Red
        else -> Color.Gray
    }

    Column(
        horizontalAlignment = Alignment.End // Align text to the right
    ) {
        Text(
            text = "₹$amount",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.Black,
            modifier = Modifier.padding(end = 8.dp)
        )
        // Simple Text Badge
        Text(
            text = status,
            fontSize = 12.sp,
            color = statusColor,
            fontWeight = FontWeight.Bold
        )
    }
}

// OLD: fun PaymentItem()
// NEW: Accept the data object
@Composable
fun PaymentItems(data: Transaction,onClick : () -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.padding(8.dp).fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Pass data from the object to your sub-composables
            Avatar(name = data.name, imageUrl = data.imageUrl)

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = data.name, fontWeight = FontWeight.Bold)
                Text(text = data.time, color = Color.Gray)
            }

            StatusComponent(status = data.status, amount = data.amount)
        }
    }
}

@Composable
fun TransactionHistory(
    onTransactionClick: (Transaction) -> Unit
) {
    // 1. STATE: Is the data loading? (Starts as TRUE)
    var isLoading by remember { mutableStateOf(true) }

    // 2. STATE: The search text
    var searchText by remember { mutableStateOf("") }

    // 3. EFFECT: Simulate a Network Call
    // This block runs AUTOMATICALLY when the screen starts.
    LaunchedEffect(Unit) {
        delay(2000) // Wait 2 seconds
        isLoading = false // Data "loaded"!
    }

    // 4. UI LOGIC: The "Switch"
    if (isLoading) {
        // STATE A: Loading Screen
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator() // The standard Android spinner
        }
    } else {
        // STATE B: The Content Screen (Your existing code)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // --- YOUR SEARCH LOGIC ---
            val filteredList = myTransactions.filter {
                it.name.contains(searchText, ignoreCase = true)
            }

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Search Transactions") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- EMPTY STATE HANDLING ---
            if (filteredList.isEmpty()) {
                // Show this if Search finds nothing
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No transactions found", color = Color.Gray)
                }
            } else {
                // Show the List
                LazyColumn {
                    items(filteredList.size) { index ->
                        PaymentItems(data = filteredList[index],
                        onClick = {onTransactionClick(filteredList[index])})
                    }
                }
            }
        }
    }
}

val myTransactions = listOf(
    // 1. Standard Success with Image
    Transaction(
        id = 1,
        name = "Netflix",
        time = "Today, 10:00 AM",
        amount = "499",
        status = "SUCCESS",
        imageUrl = "https://picsum.photos/200"
    ),

    // 2. Pending Status
    Transaction(
        id = 2,
        name = "Zomato Orders",
        time = "Today, 12:30 PM",
        amount = "350",
        status = "PENDING",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/b/bd/Zomato_Logo.svg"
        // Note: If SVG fails in Coil without a decoder, use PNG.
        // Better Safe PNG link: "https://cdn-icons-png.flaticon.com/512/732/732200.png"
    ),

    // 3. Large Amount (Salary)
    Transaction(
        id = 3,
        name = "Tech Solutions Salary",
        time = "Yesterday",
        amount = "85000",
        status = "SUCCESS",
        imageUrl = null // NULL: Should show "T" in a circle
    ),

    // 4. Failed Transaction
    Transaction(
        id = 4,
        name = "Electricity Bill",
        time = "Yesterday",
        amount = "2450",
        status = "FAILED",
        imageUrl = null // NULL: Should show "E"
    ),

    // 5. Image Check (Spotify)
    Transaction(
        id = 5,
        name = "Spotify Premium",
        time = "2 days ago",
        amount = "119",
        status = "SUCCESS",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/1/19/Spotify_logo_without_text.svg"
    ),

    // 6. Grocery (Big Basket)
    Transaction(
        id = 6,
        name = "BigBasket Groceries",
        time = "2 days ago",
        amount = "1240",
        status = "SUCCESS",
        imageUrl = "https://pbs.twimg.com/profile_images/1716786259020476416/t6hC2i8L_400x400.jpg"
    ),

    // 7. Friend Transfer
    Transaction(
        id = 7,
        name = "Rahul Kumar",
        time = "3 days ago",
        amount = "500",
        status = "SUCCESS",
        imageUrl = null // NULL: Should show "R"
    ),

    // 8. Cab Ride
    Transaction(
        id = 8,
        name = "Uber Ride",
        time = "4 days ago",
        amount = "452",
        status = "SUCCESS",
        imageUrl = "https://upload.wikimedia.org/wikipedia/commons/c/cc/Uber_logo_2018.png"
    ),

    // 9. Failed UPI
    Transaction(
        id = 9,
        name = "Unknown Merchant",
        time = "Last Week",
        amount = "10",
        status = "FAILED",
        imageUrl = null
    ),

    // 10. Rent
    Transaction(
        id = 10,
        name = "Landlord Rent",
        time = "Last Week",
        amount = "12000",
        status = "SUCCESS",
        imageUrl = null
    )
)
