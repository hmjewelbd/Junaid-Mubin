package com.example.ui.screens.games

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.age.AgeRoutineEngine
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.LocalKidsThemeExtras
import kotlin.math.sin
import kotlin.random.Random

private data class DinoObstacle(var x: Float, val width: Float, val height: Float, val isBird: Boolean)

@Composable
fun DinoRunnerGameScreen(
    highScore: Int,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onSubmitScore: (Int) -> Unit,
    onBack: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val extras = LocalKidsThemeExtras.current

    // Normalized world: width = 1000f, height = 560f, groundY = 440f
    val worldW = 1000f
    val worldH = 560f
    val groundY = 440f
    val dinoX = 150f
    val dinoSize = 62f

    var running by remember { mutableStateOf(false) }
    var gameOver by remember { mutableStateOf(false) }
    var dinoY by remember { mutableFloatStateOf(groundY - dinoSize) }
    var dinoVelY by remember { mutableFloatStateOf(0f) }
    var scoreFloat by remember { mutableFloatStateOf(0f) }
    var bestLocal by remember(highScore) { mutableIntStateOf(highScore) }
    var groundScroll by remember { mutableFloatStateOf(0f) }
    var legPhase by remember { mutableFloatStateOf(0f) }
    val obstacles = remember { mutableStateListOf<DinoObstacle>() }
    var spawnCooldown by remember { mutableFloatStateOf(1.2f) }

    fun resetGame() {
        dinoY = groundY - dinoSize
        dinoVelY = 0f
        scoreFloat = 0f
        groundScroll = 0f
        obstacles.clear()
        spawnCooldown = 1.0f
        gameOver = false
        running = true
    }

    fun jump() {
        if (!running && !gameOver) {
            resetGame()
            return
        }
        if (gameOver) {
            resetGame()
            return
        }
        if (dinoY >= groundY - dinoSize - 4f) {
            dinoVelY = -790f
        }
    }

    LaunchedEffect(running, gameOver) {
        if (!running || gameOver) return@LaunchedEffect
        var lastNs = 0L
        while (running && !gameOver) {
            withFrameNanos { ns ->
                if (lastNs == 0L) {
                    lastNs = ns
                    return@withFrameNanos
                }
                val dt = ((ns - lastNs) / 1_000_000_000f).coerceIn(0f, 0.05f)
                lastNs = ns

                val speed = (430f + scoreFloat * 2.2f).coerceAtMost(940f)
                scoreFloat += dt * 14f
                groundScroll = (groundScroll + speed * dt) % 120f
                legPhase += dt * (speed / 35f)

                // Gravity
                dinoVelY += 2150f * dt
                dinoY += dinoVelY * dt
                if (dinoY > groundY - dinoSize) {
                    dinoY = groundY - dinoSize
                    dinoVelY = 0f
                }

                // Move & spawn obstacles
                for (i in obstacles.indices.reversed()) {
                    obstacles[i].x -= speed * dt
                    if (obstacles[i].x + obstacles[i].width < -40f) {
                        obstacles.removeAt(i)
                    }
                }
                spawnCooldown -= dt
                if (spawnCooldown <= 0f) {
                    val isBird = scoreFloat > 40f && Random.nextFloat() < 0.28f
                    if (isBird) {
                        obstacles.add(DinoObstacle(worldW + 20f, 58f, 38f, true))
                    } else {
                        val h = Random.nextFloat() * 34f + 56f
                        val w = Random.nextFloat() * 20f + 36f
                        obstacles.add(DinoObstacle(worldW + 20f, w, h, false))
                    }
                    spawnCooldown = (Random.nextFloat() * 0.9f + 0.95f) * (500f / speed).coerceIn(0.65f, 1.15f)
                }

                // Collision check (generous hitbox)
                val dLeft = dinoX + 10f
                val dRight = dinoX + dinoSize - 10f
                val dTop = dinoY + 8f
                val dBottom = dinoY + dinoSize - 6f
                for (ob in obstacles) {
                    val oTop = if (ob.isBird) groundY - 122f else groundY - ob.height
                    val oBottom = oTop + ob.height
                    val hit = dRight > ob.x + 6f && dLeft < ob.x + ob.width - 6f &&
                        dBottom > oTop + 6f && dTop < oBottom - 4f
                    if (hit) {
                        val finalScore = scoreFloat.toInt()
                        if (finalScore > bestLocal) bestLocal = finalScore
                        onSubmitScore(finalScore)
                        gameOver = true
                        running = false
                        break
                    }
                }
            }
        }
    }

    val scoreInt = scoreFloat.toInt()
    val skyColor = if (extras.isDark) Color(0xFF0F172A) else Color(0xFFE0F2FE)
    val groundColor = if (extras.isDark) Color(0xFF334155) else Color(0xFF94A3B8)
    val dinoColor = if (extras.isDark) Color(0xFF38BDF8) else Color(0xFF0F766E)
    val cactusColor = if (extras.isDark) Color(0xFF4ADE80) else Color(0xFF15803D)
    val birdColor = if (extras.isDark) Color(0xFFFBBF24) else Color(0xFFB45309)

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "ডাইনো রান 🦖",
            subtitleEn = "Tap Anywhere To Jump!",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = cs.primary
        )

        ScoreBar(score = scoreInt, best = maxOf(bestLocal, scoreInt))

        Surface(
            shape = RoundedCornerShape(28.dp),
            border = BorderStroke(2.5.dp, cs.primary.copy(alpha = 0.4f)),
            color = skyColor,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { jump() })
                }
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val sx = size.width / worldW
                    val sy = size.height / worldH

                    // Decorative clouds / moon
                    drawCircle(
                        color = if (extras.isDark) Color(0xFFFDE68A).copy(alpha = 0.8f) else Color.White.copy(alpha = 0.85f),
                        radius = 34f * sx,
                        center = Offset(820f * sx, 95f * sy)
                    )
                    drawRoundRect(
                        color = Color.White.copy(alpha = if (extras.isDark) 0.14f else 0.72f),
                        topLeft = Offset(((300f - groundScroll * 0.4f + worldW) % worldW) * sx, 110f * sy),
                        size = Size(120f * sx, 30f * sy),
                        cornerRadius = CornerRadius(15f * sx, 15f * sy)
                    )

                    // Ground line & pebbles
                    drawRect(
                        color = groundColor,
                        topLeft = Offset(0f, groundY * sy),
                        size = Size(size.width, 6f * sy)
                    )
                    for (k in 0..10) {
                        val px = ((k * 120f) - groundScroll) * sx
                        drawRect(
                            color = groundColor.copy(alpha = 0.65f),
                            topLeft = Offset(px, (groundY + 22f) * sy),
                            size = Size(28f * sx, 5f * sy)
                        )
                    }

                    // Obstacles
                    obstacles.forEach { ob ->
                        val oTop = if (ob.isBird) groundY - 122f else groundY - ob.height
                        if (ob.isBird) {
                            val wingOffset = sin(legPhase * 1.4f) * 10f
                            drawRoundRect(
                                color = birdColor,
                                topLeft = Offset(ob.x * sx, (oTop + wingOffset * 0.3f) * sy),
                                size = Size(ob.width * sx, (ob.height * 0.7f) * sy),
                                cornerRadius = CornerRadius(12f * sx, 12f * sy)
                            )
                            drawRect(
                                color = birdColor,
                                topLeft = Offset((ob.x + 12f) * sx, (oTop - wingOffset) * sy),
                                size = Size(22f * sx, 14f * sy)
                            )
                        } else {
                            drawRoundRect(
                                color = cactusColor,
                                topLeft = Offset(ob.x * sx, oTop * sy),
                                size = Size(ob.width * sx, ob.height * sy),
                                cornerRadius = CornerRadius(10f * sx, 10f * sy)
                            )
                            drawRoundRect(
                                color = cactusColor,
                                topLeft = Offset((ob.x - 10f) * sx, (oTop + 18f) * sy),
                                size = Size(14f * sx, 22f * sy),
                                cornerRadius = CornerRadius(6f * sx, 6f * sy)
                            )
                        }
                    }

                    // Dino body
                    drawRoundRect(
                        color = dinoColor,
                        topLeft = Offset(dinoX * sx, dinoY * sy),
                        size = Size((dinoSize - 8f) * sx, (dinoSize - 14f) * sy),
                        cornerRadius = CornerRadius(12f * sx, 12f * sy)
                    )
                    // Head
                    drawRoundRect(
                        color = dinoColor,
                        topLeft = Offset((dinoX + 26f) * sx, (dinoY - 18f) * sy),
                        size = Size(38f * sx, 30f * sy),
                        cornerRadius = CornerRadius(8f * sx, 8f * sy)
                    )
                    // Eye
                    drawCircle(
                        color = Color.White,
                        radius = 5f * sx,
                        center = Offset((dinoX + 52f) * sx, (dinoY - 6f) * sy)
                    )
                    // Legs animation
                    val swing = if (dinoY < groundY - dinoSize - 2f) 0f else sin(legPhase) * 8f
                    drawRect(
                        color = dinoColor,
                        topLeft = Offset((dinoX + 10f) * sx, (dinoY + dinoSize - 16f + swing.coerceAtLeast(0f)) * sy),
                        size = Size(12f * sx, 16f * sy)
                    )
                    drawRect(
                        color = dinoColor,
                        topLeft = Offset((dinoX + 30f) * sx, (dinoY + dinoSize - 16f + (-swing).coerceAtLeast(0f)) * sy),
                        size = Size(12f * sx, 16f * sy)
                    )
                }

                if (!running || gameOver) {
                    GameOverlayPrompt(
                        title = if (gameOver) "গেম ওভার! স্কোর: ${AgeRoutineEngine.toBanglaDigits(scoreInt)}" else "ডাইনো রান শুরু করুন!",
                        subtitle = if (gameOver) "আবার খেলতে ট্যাপ করুন বা নিচের বাটনে চাপুন" else "স্ক্রিনে যেকোনো জায়গায় ট্যাপ করে লাফ দিন!",
                        buttonLabel = if (gameOver) "আবার খেলুন 🔄" else "শুরু করুন ▶",
                        onClick = { resetGame() }
                    )
                }
            }
        }

        BounceSurface(
            onClick = { jump() },
            color = cs.primary,
            contentColor = cs.onPrimary,
            shape = RoundedCornerShape(50.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .height(58.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("লাফ দিন! ⬆️ (TAP TO JUMP)", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
            }
        }
    }
}

private data class PipeObstacle(var x: Float, val gapCenterY: Float, var scored: Boolean = false)

@Composable
fun FlappyStarGameScreen(
    highScore: Int,
    totalStars: Int,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onSubmitScore: (Int) -> Unit,
    onBack: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val extras = LocalKidsThemeExtras.current

    val worldW = 700f
    val worldH = 1000f
    val birdX = 180f
    val birdR = 26f
    val pipeW = 88f
    val gapH = 240f

    var running by remember { mutableStateOf(false) }
    var gameOver by remember { mutableStateOf(false) }
    var birdY by remember { mutableFloatStateOf(worldH * 0.48f) }
    var birdVel by remember { mutableFloatStateOf(0f) }
    var score by remember { mutableIntStateOf(0) }
    var bestLocal by remember(highScore) { mutableIntStateOf(highScore) }
    val pipes = remember { mutableStateListOf<PipeObstacle>() }
    var spawnTimer by remember { mutableFloatStateOf(0f) }

    fun resetGame() {
        birdY = worldH * 0.48f
        birdVel = -360f
        score = 0
        pipes.clear()
        spawnTimer = 0.2f
        gameOver = false
        running = true
    }

    fun flap() {
        if (!running || gameOver) {
            resetGame()
        } else {
            birdVel = -490f
        }
    }

    LaunchedEffect(running, gameOver) {
        if (!running || gameOver) return@LaunchedEffect
        var lastNs = 0L
        while (running && !gameOver) {
            withFrameNanos { ns ->
                if (lastNs == 0L) {
                    lastNs = ns
                    return@withFrameNanos
                }
                val dt = ((ns - lastNs) / 1_000_000_000f).coerceIn(0f, 0.05f)
                lastNs = ns

                birdVel += 1280f * dt
                birdY += birdVel * dt

                val speed = (240f + score * 5f).coerceAtMost(420f)
                spawnTimer -= dt
                if (spawnTimer <= 0f) {
                    val gapY = Random.nextFloat() * 440f + 240f
                    pipes.add(PipeObstacle(worldW + 40f, gapY))
                    spawnTimer = 1.65f
                }

                for (i in pipes.indices.reversed()) {
                    val p = pipes[i]
                    p.x -= speed * dt
                    if (!p.scored && p.x + pipeW < birdX) {
                        p.scored = true
                        score++
                        if (score > bestLocal) bestLocal = score
                    }
                    if (p.x + pipeW < -20f) pipes.removeAt(i)
                }

                val outOfBounds = birdY - birdR < 0f || birdY + birdR > worldH - 40f
                val hitPipe = pipes.any { p ->
                    val inX = birdX + birdR - 4f > p.x && birdX - birdR + 4f < p.x + pipeW
                    val inGap = birdY - birdR + 4f > p.gapCenterY - gapH / 2f &&
                        birdY + birdR - 4f < p.gapCenterY + gapH / 2f
                    inX && !inGap
                }

                if (outOfBounds || hitPipe) {
                    if (score > bestLocal) bestLocal = score
                    onSubmitScore(score)
                    gameOver = true
                    running = false
                }
            }
        }
    }

    val skyColor = if (extras.isDark) Color(0xFF171127) else Color(0xFFE0F2FE)
    val pipeColor = if (extras.isDark) Color(0xFF10B981) else Color(0xFF059669)
    val birdColor = Color(0xFFFBBF24)

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "ফ্ল্যাপি স্টার 🐤",
            subtitleEn = "Tap To Fly Between Pipes!",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = cs.primary
        )

        ScoreBar(score = score, best = maxOf(bestLocal, score))

        Surface(
            shape = RoundedCornerShape(28.dp),
            border = BorderStroke(2.5.dp, cs.primary.copy(alpha = 0.4f)),
            color = skyColor,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { flap() })
                }
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val sx = size.width / worldW
                    val sy = size.height / worldH

                    pipes.forEach { p ->
                        val topH = (p.gapCenterY - gapH / 2f).coerceAtLeast(0f)
                        val botTop = p.gapCenterY + gapH / 2f
                        drawRoundRect(
                            color = pipeColor,
                            topLeft = Offset(p.x * sx, 0f),
                            size = Size(pipeW * sx, topH * sy),
                            cornerRadius = CornerRadius(14f * sx, 14f * sy)
                        )
                        drawRoundRect(
                            color = pipeColor,
                            topLeft = Offset(p.x * sx, botTop * sy),
                            size = Size(pipeW * sx, (worldH - botTop) * sy),
                            cornerRadius = CornerRadius(14f * sx, 14f * sy)
                        )
                    }

                    // Ground strip
                    drawRect(
                        color = if (extras.isDark) Color(0xFF475569) else Color(0xFF92400E),
                        topLeft = Offset(0f, (worldH - 40f) * sy),
                        size = Size(size.width, 40f * sy)
                    )

                    // Flappy star bird
                    drawCircle(
                        color = birdColor,
                        radius = birdR * sx,
                        center = Offset(birdX * sx, birdY * sy)
                    )
                    drawCircle(
                        color = Color.White,
                        radius = 7f * sx,
                        center = Offset((birdX + 10f) * sx, (birdY - 6f) * sy)
                    )
                    drawCircle(
                        color = Color.Black,
                        radius = 3.5f * sx,
                        center = Offset((birdX + 12f) * sx, (birdY - 6f) * sy)
                    )
                }

                if (!running || gameOver) {
                    GameOverlayPrompt(
                        title = if (gameOver) "গেম ওভার! স্কোর: ${AgeRoutineEngine.toBanglaDigits(score)}" else "ফ্ল্যাপি স্টার!",
                        subtitle = if (gameOver) "আবার উড়তে ট্যাপ করুন!" else "স্ক্রিনে ট্যাপ করে উড়ে চলুন!",
                        buttonLabel = if (gameOver) "আবার খেলুন 🔄" else "উড়া শুরু ▶",
                        onClick = { resetGame() }
                    )
                }
            }
        }

        BounceSurface(
            onClick = { flap() },
            color = cs.primary,
            contentColor = cs.onPrimary,
            shape = RoundedCornerShape(50.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .height(58.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("উপরে উড়ুন! 🕊️ (TAP)", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
            }
        }
    }
}

@Composable
internal fun ScoreBar(score: Int, best: Int) {
    val cs = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = cs.primaryContainer,
            contentColor = cs.onPrimaryContainer,
            modifier = Modifier.weight(1f)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("স্কোর", style = MaterialTheme.typography.labelLarge, color = cs.onPrimaryContainer)
                Text(
                    AgeRoutineEngine.toBanglaDigits(score),
                    fontFamily = BalooDa2FontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 22.sp,
                    color = cs.onPrimaryContainer
                )
            }
        }
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = cs.secondaryContainer,
            contentColor = cs.onSecondaryContainer,
            modifier = Modifier.weight(1f)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("সেরা 🏆", style = MaterialTheme.typography.labelLarge, color = cs.onSecondaryContainer)
                Text(
                    AgeRoutineEngine.toBanglaDigits(best),
                    fontFamily = BalooDa2FontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 22.sp,
                    color = cs.onSecondaryContainer
                )
            }
        }
    }
}

@Composable
internal fun GameOverlayPrompt(
    title: String,
    subtitle: String,
    buttonLabel: String,
    onClick: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = cs.surface.copy(alpha = 0.94f),
            contentColor = cs.onSurface,
            border = BorderStroke(2.dp, cs.primary.copy(alpha = 0.5f)),
            shadowElevation = 8.dp,
            modifier = Modifier.padding(24.dp)
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = title,
                    fontFamily = BalooDa2FontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 24.sp,
                    color = cs.primary,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = cs.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                BounceSurface(
                    onClick = onClick,
                    color = cs.primary,
                    contentColor = cs.onPrimary,
                    shape = RoundedCornerShape(50.dp),
                    modifier = Modifier.height(50.dp)
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = 24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(buttonLabel, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }
            }
        }
    }
}
