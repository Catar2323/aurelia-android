
package com.catar.aurelia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.catar.aurelia.data.AureliaDatabase
import com.catar.aurelia.data.DatabaseProvider

private val DarkBackground = Color(0xFF0B0C12)
private val Gold = Color(0xFFD6B477)
private val SoftWhite = Color(0xFFF4EEE5)

class MainActivity : ComponentActivity() {

    private lateinit var database: AureliaDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        database = DatabaseProvider.getDatabase(applicationContext)

        setContent {
            MaterialTheme {
                AureliaHome()
            }
        }
    }
}

@Composable
fun AureliaHome() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = DarkBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            Text(
                text = "A U R E L I A",
                color = Gold,
                fontSize = 25.sp,
                fontWeight = FontWeight.Light
            )

            Text(
                text = "YOUR PERSONAL AI COMPANION",
                color = Color.LightGray,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Area foto realistis AURELIA

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(390.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF35313A),
                                Color(0xFF17151D),
                                Color(0xFF101016)
                            )
                        ),
                        RoundedCornerShape(24.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "AURELIA",
                        color = Gold,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Light
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "REALISTIC HUMAN PORTRAIT",
                        color = SoftWhite,
                        fontSize = 11.sp,
                        letterSpacing = 2.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Foto realistis AURELIA\nakan dipasang di sini",
                        color = Color.LightGray,
                        fontSize = 13.sp,
                        lineHeight = 21.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Halo, aku AURELIA ❤️",
                color = SoftWhite,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Aku siap menemani percakapanmu.",
                color = Color.LightGray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "EXPLORE AURELIA",
                color = Gold,
                fontSize = 12.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            FeatureCard("💬", "AI Conversation", "Percakapan dengan AURELIA")
            FeatureCard("🧠", "Local Memory", "Memori identitas dan proyek")
            FeatureCard("👗", "Custom Outfit", "Kustomisasi pakaian AURELIA")
            FeatureCard("🎙", "Voice Assistant", "Fitur suara dan percakapan")

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "AURELIA • VERSION 1.0",
                color = Color.Gray,
                fontSize = 10.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun FeatureCard(
    icon: String,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF191923)
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = icon,
                fontSize = 25.sp
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = title,
                    color = Gold,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = description,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
