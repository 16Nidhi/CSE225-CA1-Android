package com.example.cse225ca1android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CourseList()
        }
    }
}
@Composable
fun CourseList() {
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit)
    {
        delay(2000)
        loading = false
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            text = "Available Courses",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(10.dp))

        if (loading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn {
                item { CourseCard("Android", "4 Months", 5) }
                item { CourseCard("DBMS", "3 Months", 4) }
                item { CourseCard("DSA", "4 Months", 5) }
                item { CourseCard("OS", "3 Months", 4) }
                item { CourseCard("AI", "4 Months", 4) }
                item { CourseCard("Computer Networks", "3 Months", 3) }
            }
        }
    }
}

@Composable
fun CourseCard(name: String, duration: String, rating: Int) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Duration: $duration",
                color = Color.Black
            )

            Row(modifier = Modifier.padding(top = 8.dp)) {
                repeat(rating) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFC107)
                    )
                }
            }
        }
    }
}
