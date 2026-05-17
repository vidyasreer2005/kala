package com.example.kala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kala.ui.theme.KalaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            KalaTheme {
                KashtaKalaHome()
            }
        }
    }
}

@Composable
fun KashtaKalaHome() {

    val categories = listOf(
        "All",
        "Sofas",
        "Beds",
        "Cabinets",
        "Tables",
        "Chairs"
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F5F5)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                text = "Kashta-Kala",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF222222)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Modern Design Catalog",
                fontSize = 20.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Search furniture...")
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            LazyRow {

                items(categories) { category ->

                    AssistChip(
                        onClick = { },
                        label = {
                            Text(category)
                        },
                        modifier = Modifier.padding(end = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            FurnitureCard(
                title = "Modern Teak Sofa",
                category = "SOFAS",
                description = "Minimalist 3-seater teak sofa."
            )

            Spacer(modifier = Modifier.height(16.dp))

            FurnitureCard(
                title = "Queen Sheesham Bed",
                category = "BEDS",
                description = "Traditional modern bed frame."
            )

            Spacer(modifier = Modifier.height(16.dp))

            FurnitureCard(
                title = "Floating Wall Cabinet",
                category = "CABINETS",
                description = "Space-saving storage solution."
            )
        }
    }
}

@Composable
fun FurnitureCard(
    title: String,
    category: String,
    description: String
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Furniture Image",
                    color = Color.DarkGray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = category,
                color = Color(0xFFFF9800),
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = description,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { }
            ) {

                Text("View Design")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {

    KalaTheme {
        KashtaKalaHome()
    }
}