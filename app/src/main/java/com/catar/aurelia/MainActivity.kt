
package com.catar.aurelia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import kotlinx.coroutines.delay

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

    val character = rememberAureliaCharacterState()

    val transition = rememberInfiniteTransition(label = "aurelia")

    // Gerakan bernapas
    val breathScale by transition.animateFloat(
        initialValue = 1f,
        targetValue = 1.025f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 2200,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breathing"
    )

    // Gerakan tubuh naik turun
    val bodyMovement by transition.animateFloat(
        initialValue = -7f,
        targetValue = 7f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 2600,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "body"
    )

    // Gerakan kepala
    val headMovement by transition.animateFloat(
        initialValue = -1.2f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 3400,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "head"
    )

    // Kedipan mata otomatis
    var blinking by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(2800)
            blinking = true
            delay(140)
            blinking = false
        }
    }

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

            Spacer(Modifier.height(4.dp))

            Text(
                text = "YOUR PERSONAL AI COMPANION",
                color = Color.LightGray,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(22.dp))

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
                    contentDescription = "AURELIA Animated Portrait",
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = breathScale
                            scaleY = breathScale
                            translationY = bodyMovement
                            rotationZ = headMovement
                        },
                    contentScale = ContentScale.Crop
                )

                // Efek kedipan visual sederhana.
                // Ini bukan kedipan mata anatomis pada foto.
                if (blinking) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(2.dp)
                            .align(Alignment.Center)
                            .background(
                                Color.White.copy(alpha = 0.12f)
                            )
                    )
                }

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
                        text = when (character.emotion) {
                            AureliaEmotion.HAPPY ->
                                "Aku senang bertemu denganmu ❤️"

                            AureliaEmotion.SAD ->
                                "Aku sedang sedikit sedih."

                            AureliaEmotion.ANGRY ->
                                "Aku sedang kesal."

                            AureliaEmotion.SHY ->
                                "Aku jadi malu... 😊"

                            AureliaEmotion.SURPRISED ->
                                "Wah, mengejutkan!"

                            AureliaEmotion.JEALOUS ->
                                "Aku sedikit cemburu."

                            AureliaEmotion.SLEEPY ->
                                "Aku masih mengantuk..."

                            AureliaEmotion.ROMANTIC ->
                                "Senang bisa dekat denganmu ❤️"

                            else ->
                                "Halo, aku AURELIA ❤️"
                        },
                        color = Color.White,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(5.dp))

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

                    Spacer(Modifier.width(7.dp))

                    Text(
                        text = "AURELIA",
                        color = Color.White,
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text = "CHARACTER EMOTIONS",
                color = Gold,
                fontSize = 13.sp,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(12.dp))

            val emotions = listOf(
                AureliaEmotion.NEUTRAL to "😐 Normal",
                AureliaEmotion.HAPPY to "😊 Senang",
                AureliaEmotion.SAD to "😢 Sedih",
                AureliaEmotion.ANGRY to "😠 Marah",
                AureliaEmotion.SHY to "☺️ Malu",
                AureliaEmotion.SURPRISED to "😲 Terkejut",
                AureliaEmotion.JEALOUS to "🥺 Cemburu",
                AureliaEmotion.SLEEPY to "😴 Mengantuk",
                AureliaEmotion.ROMANTIC to "❤️ Romantis"
            )

            emotions.forEach { (emotion, label) ->

                Button(
                    onClick = {
                        character.changeEmotion(emotion)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (character.emotion == emotion)
                                Gold
                            else
                                CardBackground,
                        contentColor =
                            if (character.emotion == emotion)
                                Color.Black
                            else
                                SoftWhite
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(label)
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = "AURELIA • VERSION 1.2",
                color = Gold,
                fontSize = 11.sp,
                modifier = Modifier.align(
                    Alignment.CenterHorizontally
                )
            )

            Spacer(Modifier.height(20.dp))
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

            Text(text = icon, fontSize = 26.sp)

            Spacer(Modifier.width(16.dp))

            Column {

                Text(
                    text = title,
                    color = Gold,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = description,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
