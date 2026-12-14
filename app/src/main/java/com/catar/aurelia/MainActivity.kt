
package com.catar.aurelia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.catar.aurelia.data.AureliaDatabase
import com.catar.aurelia.data.DatabaseProvider

private val DarkBackground = Color(0xFF0B0C12)
private val Gold = Color(0xFFD6B477)
private val SoftWhite = Color(0xFFF4EEE5)
private val CardBackground = Color(0xFF191923)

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

    val transition = rememberInfiniteTransition()

    val portraitScale by transition.animateFloat(
        initialValue = 1f,
        targetValue = 1.025f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800),
            repeatMode = RepeatMode.Reverse
        )
    )

    val portraitOffset by transition.animateFloat(
        initialValue = 0f,
        targetValue = -4f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800),
            repeatMode = RepeatMode.Reverse
        )
    )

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
                fontSize = 27.sp,
                fontWeight = FontWeight.Light
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "YOUR PERSONAL AI COMPANION",
                color = Color.LightGray,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(22.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(430.dp)
                    .clip(RoundedCornerShape(24.dp))
            ) {

                Image(
                    painter = painterResource(
                        id = R.drawable.aurelia_portrait
                    ),
                    contentDescription = "AURELIA Portrait",
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = portraitScale
                            scaleY = portraitScale
                            translationY = portraitOffset
                        },
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.88f)
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(20.dp)
                ) {

                    Text(
                        text = "Halo, aku AURELIA ❤️",
                        color = Color.White,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "Senang bertemu denganmu.",
                        color = SoftWhite,
                        fontSize = 14.sp
                    )
                }

                Row(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(14.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.Black.copy(alpha = 0.55f))
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFF65D68A))
                    )

                    Spacer(modifier = Modifier.width(7.dp))

                    Text(
                        text = "AURELIA",
                        color = Color.White,
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "EXPLORE AURELIA",
                color = Gold,
                fontSize = 13.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            FeatureCard(
                "💬",
                "AI Conversation",
                "Percakapan bersama AURELIA"
            )

            FeatureCard(
                "🧠",
                "Local Memory",
                "Memori identitas dan proyek"
            )

            FeatureCard(
                "👗",
                "Custom Outfit",
                "Kustomisasi pakaian"
            )

            FeatureCard(
                "🎙",
                "Voice Assistant",
                "Percakapan menggunakan suara"
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "AURELIA • VERSION 1.0",
                color = Gold,
                fontSize = 11.sp,
                modifier = Modifier.align(
                    Alignment.CenterHorizontally
                )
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
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {

        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = icon,
                fontSize = 26.sp
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {

                Text(
                    text = title,
                    color = Gold,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = description,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
