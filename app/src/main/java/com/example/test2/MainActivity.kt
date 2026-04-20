package com.example.test2

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.test2.ui.theme.Test2Theme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Data class representing game items
data class GameItem(
    val id: Int,
    val imageResId: Int,
    val name: String,
    val hints: List<String>
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Test2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WhoAmIGame(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun WhoAmIGame(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val allItems = remember {
        listOf(
            GameItem(1, R.drawable.fil, "Elephant", listOf(
                "I am the largest land animal.",
                "I have a very long trunk.",
                "I have big ears and tusks."
            )),
            GameItem(2, R.drawable.lion, "Lion", listOf(
                "I am known as the King of the Jungle.",
                "Males have a large mane around their heads.",
                "I live in a group called a pride."
            )),
            GameItem(3, R.drawable.zebra, "Zebra", listOf(
                "I look like a horse but with stripes.",
                "My patterns are black and white.",
                "No two of us have the same stripe pattern."
            )),
            GameItem(4, R.drawable.zurafa, "Giraffe", listOf(
                "I am the tallest animal in the world.",
                "I have a very long neck to reach high leaves.",
                "I have a blue-purple tongue."
            )),
            GameItem(5, R.drawable.maymun, "Monkey", listOf(
                "I am very good at climbing trees.",
                "I love to eat bananas.",
                "I use my tail to swing from branches."
            )),
            GameItem(6, R.drawable.balina, "Whale", listOf(
                "I am the largest animal in the ocean.",
                "I breathe air through a blowhole on my head.",
                "I am a mammal, not a fish."
            )),
            GameItem(7, R.drawable.cita, "Cheetah", listOf(
                "I am the fastest land animal in the world.",
                "I have black spots on my golden fur.",
                "I have distinctive black 'tear marks' running from my eyes."
            )),
            GameItem(8, R.drawable.geyik, "Deer", listOf(
                "I have large antlers on my head.",
                "I am known for being very graceful and shy.",
                "I live in forests and love to eat grass and leaves."
            )),
            GameItem(9, R.drawable.at, "Horse", listOf(
                "I have a long mane and a tail.",
                "People can ride on my back.",
                "I say 'Neigh' and I can gallop very fast."
            )),
            GameItem(10, R.drawable.penguen, "Penguin", listOf(
                "I am a bird that cannot fly.",
                "I am a great swimmer and I love the cold.",
                "I live in the Southern Hemisphere, mostly in Antarctica."
            ))
        )
    }

    // Helper to play sound
    fun playSound(resName: String) {
        val resId = context.resources.getIdentifier(resName, "raw", context.packageName)
        if (resId != 0) {
            MediaPlayer.create(context, resId).start()
        }
    }

    // Game States
    var shuffledItems by remember { mutableStateOf(allItems.shuffled()) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    val currentTarget by remember(currentQuestionIndex, shuffledItems) {
        derivedStateOf { shuffledItems[currentQuestionIndex] }
    }
    
    var currentHintIndex by remember { mutableIntStateOf(0) }
    var timeLeft by remember { mutableIntStateOf(20) }
    var remainingLives by remember { mutableIntStateOf(3) }
    var feedbackText by remember { mutableStateOf("") }
    var feedbackColor by remember { mutableStateOf(Color.Black) }
    var isLost by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }
    var isGameFinished by remember { mutableStateOf(false) }

    // Animations
    val infiniteTransition = rememberInfiniteTransition(label = "timerPulse")
    val timerScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (timeLeft < 5 && !isCorrect) 1.3f else 1f,
        animationSpec = infiniteRepeatable(tween(500), RepeatMode.Reverse),
        label = "scale"
    )

    val feedbackAlpha by animateFloatAsState(
        targetValue = if (feedbackText.isNotEmpty()) 1f else 0f,
        animationSpec = tween(300), label = "alpha"
    )

    val shakeOffset = remember { Animatable(0f) }

    // Timer Logic
    LaunchedEffect(timeLeft, isLost, isCorrect, isGameFinished) {
        if (timeLeft > 0 && !isLost && !isCorrect && !isGameFinished) {
            delay(1000L)
            timeLeft--
        } else if (timeLeft == 0 && !isLost && !isCorrect && !isGameFinished) {
            isLost = true
            playSound("game_over")
        }
    }

    LaunchedEffect(feedbackText) {
        if (feedbackText == "WRONG!") {
            playSound("wrong")
            // Shake animation
            repeat(3) {
                shakeOffset.animateTo(15f, spring(stiffness = Spring.StiffnessHigh))
                shakeOffset.animateTo(-15f, spring(stiffness = Spring.StiffnessHigh))
            }
            shakeOffset.animateTo(0f)
            delay(500L)
            feedbackText = ""
        } else if (feedbackText == "CORRECT!") {
            playSound("correct")
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .graphicsLayer(translationX = shakeOffset.value),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Info
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Question: ${currentQuestionIndex + 1}/${shuffledItems.size}", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(
                        text = "Lives: ${"❤️".repeat(remainingLives)}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(text = "Who Am I?", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                Text(
                    text = "Timer: $timeLeft",
                    fontSize = 16.sp,
                    color = if (timeLeft < 5) Color.Red else Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.scale(timerScale)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Crossfade for smooth question transitions
            Crossfade(targetState = currentTarget, label = "QuestionFade", modifier = Modifier.weight(1f)) { target ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Hint Section
                    Text(
                        text = "Hint ${currentHintIndex + 1}: ${target.hints[currentHintIndex]}",
                        fontSize = 18.sp,
                        textAlign = TextAlign.Center,
                        minLines = 3,
                        modifier = Modifier.padding(bottom = 16.dp).fillMaxWidth()
                    )

                    // Image Grid
                    val displayedItems = remember(target) { allItems.shuffled() }
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(8.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(displayedItems) { item ->
                            ImageCard(item, isCorrect && item.id == target.id) {
                                if (!isLost && !isCorrect && !isGameFinished) {
                                    if (item.id == target.id) {
                                        feedbackText = "CORRECT!"
                                        feedbackColor = Color(0xFF4CAF50)
                                        isCorrect = true
                                    } else {
                                        feedbackText = "WRONG!"
                                        feedbackColor = Color.Red
                                        remainingLives--
                                        if (remainingLives <= 0) {
                                            isLost = true
                                            playSound("game_over")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Feedback Message
            Text(
                text = feedbackText,
                color = feedbackColor,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(vertical = 12.dp).graphicsLayer(alpha = feedbackAlpha)
            )

            // Control Buttons
            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (!isCorrect && !isGameFinished) {
                    Button(
                        onClick = {
                            playSound("click")
                            if (currentHintIndex < 2) {
                                currentHintIndex++
                                feedbackText = ""
                            } else {
                                isLost = true
                                playSound("game_over")
                            }
                        },
                        enabled = !isLost,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                    ) {
                        Text(text = "Next Hint")
                    }
                }

                if (isCorrect && !isGameFinished) {
                    Button(
                        onClick = {
                            playSound("click")
                            if (currentQuestionIndex < shuffledItems.size - 1) {
                                currentQuestionIndex++
                                currentHintIndex = 0
                                timeLeft = 20
                                feedbackText = ""
                                isCorrect = false
                            } else {
                                isGameFinished = true
                                playSound("win")
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = if (currentQuestionIndex < shuffledItems.size - 1) "Next Question" else "Finish Round")
                    }
                }
            }
        }

        // Win/Loss Overlays (unchanged but can add animations here too)
        if (isGameFinished) {
            OverlayScreen("CONGRATS!", "You successfully identified all animals!", "NEW GAME", Color(0xFF4CAF50)) {
                shuffledItems = allItems.shuffled()
                currentQuestionIndex = 0
                currentHintIndex = 0
                timeLeft = 20
                remainingLives = 3
                feedbackText = ""
                isLost = false
                isCorrect = false
                isGameFinished = false
            }
        }

        if (isLost) {
            OverlayScreen("GAME OVER!", if (remainingLives <= 0) "No lives left!" else "Time or hints exhausted!", "RETRY", Color.Red) {
                shuffledItems = allItems.shuffled()
                currentQuestionIndex = 0
                currentHintIndex = 0
                timeLeft = 20
                remainingLives = 3
                feedbackText = ""
                isLost = false
                isCorrect = false
                isGameFinished = false
            }
        }
    }
}

@Composable
fun ImageCard(item: GameItem, isCorrectTarget: Boolean, onClick: () -> Unit) {
    val scale by animateFloatAsState(targetValue = if (isCorrectTarget) 1.1f else 1f, label = "cardScale")
    
    Card(
        modifier = Modifier
            .aspectRatio(1f)
            .scale(scale)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(if (isCorrectTarget) 12.dp else 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCorrectTarget) Color(0xFFE8F5E9) else Color.White
        )
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = item.imageResId),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().padding(12.dp)
            )
        }
    }
}

@Composable
fun OverlayScreen(title: String, description: String, buttonText: String, buttonColor: Color, onRestart: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.92f)).clickable { },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Text(text = title, color = buttonColor, fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)
            Text(text = description, color = Color.White, fontSize = 18.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 12.dp))
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = onRestart, colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black)) {
                Text(buttonText)
            }
        }
    }
}

fun generateRoundItems(all: List<GameItem>): List<GameItem> {
    return all.shuffled()
}
