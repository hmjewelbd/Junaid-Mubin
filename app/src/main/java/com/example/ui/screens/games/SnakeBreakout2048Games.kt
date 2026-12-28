package com.example.ui.screens.games

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Undo
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.age.AgeRoutineEngine
import com.example.ui.components.BounceSurface
import com.example.ui.components.KidsTopBar
import com.example.ui.theme.BalooDa2FontFamily
import com.example.ui.theme.LocalKidsThemeExtras
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.random.Random

private enum class Dir { UP, DOWN, LEFT, RIGHT }

@Composable
fun SnakeGameScreen(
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
    val gridCols = 16
    val gridRows = 16

    var running by remember { mutableStateOf(false) }
    var gameOver by remember { mutableStateOf(false) }
    var snake by remember { mutableStateOf(listOf(8 to 8, 7 to 8, 6 to 8)) }
    var direction by remember { mutableStateOf(Dir.RIGHT) }
    var pendingDir by remember { mutableStateOf(Dir.RIGHT) }
    var food by remember { mutableStateOf(12 to 8) }
    var score by remember { mutableIntStateOf(0) }
    var bestLocal by remember(highScore) { mutableIntStateOf(highScore) }

    fun spawnFood(current: List<Pair<Int, Int>>): Pair<Int, Int> {
        val occupied = current.toSet()
        val free = mutableListOf<Pair<Int, Int>>()
        for (x in 0 until gridCols) {
            for (y in 0 until gridRows) {
                val p = x to y
                if (p !in occupied) free.add(p)
            }
        }
        return if (free.isNotEmpty()) free.random() else 0 to 0
    }

    fun resetGame() {
        snake = listOf(8 to 8, 7 to 8, 6 to 8)
        direction = Dir.RIGHT
        pendingDir = Dir.RIGHT
        food = spawnFood(snake)
        score = 0
        gameOver = false
        running = true
    }

    fun steer(newDir: Dir) {
        val opposite = when (direction) {
            Dir.UP -> Dir.DOWN
            Dir.DOWN -> Dir.UP
            Dir.LEFT -> Dir.RIGHT
            Dir.RIGHT -> Dir.LEFT
        }
        if (newDir != opposite) pendingDir = newDir
    }

    LaunchedEffect(running, gameOver) {
        if (!running || gameOver) return@LaunchedEffect
        while (running && !gameOver) {
            val tickMs = (200L - (score * 4L)).coerceAtLeast(85L)
            delay(tickMs)
            direction = pendingDir
            val head = snake.first()
            val next = when (direction) {
                Dir.UP -> head.first to (head.second - 1)
                Dir.DOWN -> head.first to (head.second + 1)
                Dir.LEFT -> (head.first - 1) to head.second
                Dir.RIGHT -> (head.first + 1) to head.second
            }
            val hitWall = next.first !in 0 until gridCols || next.second !in 0 until gridRows
            val hitSelf = next in snake
            if (hitWall || hitSelf) {
                if (score > bestLocal) bestLocal = score
                onSubmitScore(score)
                gameOver = true
                running = false
            } else {
                val grew = next == food
                val newBody = listOf(next) + if (grew) snake else snake.dropLast(1)
                snake = newBody
                if (grew) {
                    score += 10
                    if (score > bestLocal) bestLocal = score
                    food = spawnFood(newBody)
                }
            }
        }
    }

    val boardBg = if (extras.isDark) Color(0xFF0E2920) else Color(0xFFDCFCE7)
    val snakeHead = if (extras.isDark) Color(0xFF34D399) else Color(0xFF047857)
    val snakeBody = if (extras.isDark) Color(0xFF10B981) else Color(0xFF10B981)
    val appleColor = Color(0xFFEF4444)

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "ক্লাসিক স্নেক 🐍",
            subtitleEn = "Swipe Or Use Arrow Buttons",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = cs.tertiary
        )

        ScoreBar(score = score, best = maxOf(bestLocal, score))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(3.dp, snakeHead.copy(alpha = 0.65f)),
                color = boardBg,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .pointerInput(Unit) {
                        var dx = 0f
                        var dy = 0f
                        detectDragGestures(
                            onDragStart = { dx = 0f; dy = 0f },
                            onDragEnd = {
                                if (abs(dx) > abs(dy)) {
                                    if (dx > 20f) steer(Dir.RIGHT) else if (dx < -20f) steer(Dir.LEFT)
                                } else {
                                    if (dy > 20f) steer(Dir.DOWN) else if (dy < -20f) steer(Dir.UP)
                                }
                            },
                            onDrag = { change, amount ->
                                change.consume()
                                dx += amount.x
                                dy += amount.y
                            }
                        )
                    }
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Canvas(modifier = Modifier.fillMaxSize().padding(6.dp)) {
                        val cw = size.width / gridCols
                        val ch = size.height / gridRows

                        // Subtle grid dots
                        for (gx in 0 until gridCols) {
                            for (gy in 0 until gridRows) {
                                drawCircle(
                                    color = snakeHead.copy(alpha = 0.08f),
                                    radius = 2f,
                                    center = Offset((gx + 0.5f) * cw, (gy + 0.5f) * ch)
                                )
                            }
                        }

                        // Apple
                        drawCircle(
                            color = appleColor,
                            radius = (minOf(cw, ch) * 0.4f),
                            center = Offset((food.first + 0.5f) * cw, (food.second + 0.5f) * ch)
                        )

                        // Snake
                        snake.forEachIndexed { i, (x, y) ->
                            drawRoundRect(
                                color = if (i == 0) snakeHead else snakeBody,
                                topLeft = Offset(x * cw + 2f, y * ch + 2f),
                                size = Size(cw - 4f, ch - 4f),
                                cornerRadius = CornerRadius(6f, 6f)
                            )
                        }
                    }

                    if (!running || gameOver) {
                        GameOverlayPrompt(
                            title = if (gameOver) "গেম ওভার! স্কোর: ${AgeRoutineEngine.toBanglaDigits(score)}" else "নোকিয়া স্নেক!",
                            subtitle = if (gameOver) "আবার খেলুন!" else "সুয়াইপ বা নিচের বাটন দিয়ে সাপ চালান",
                            buttonLabel = if (gameOver) "আবার খেলুন 🔄" else "শুরু করুন ▶",
                            onClick = { resetGame() }
                        )
                    }
                }
            }
        }

        // Tactile D-pad controls
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            DpadButton(onClick = { steer(Dir.UP) }) {
                Icon(Icons.Rounded.KeyboardArrowUp, contentDescription = "উপরে")
            }
            Row(horizontalArrangement = Arrangement.spacedBy(52.dp)) {
                DpadButton(onClick = { steer(Dir.LEFT) }) {
                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = "বামে")
                }
                DpadButton(onClick = { steer(Dir.RIGHT) }) {
                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = "ডানে")
                }
            }
            DpadButton(onClick = { steer(Dir.DOWN) }) {
                Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = "নিচে")
            }
        }
    }
}

@Composable
private fun DpadButton(
    onClick: () -> Unit,
    icon: @Composable () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    BounceSurface(
        onClick = onClick,
        color = cs.surfaceVariant,
        contentColor = cs.onSurface,
        border = BorderStroke(1.5.dp, cs.primary.copy(alpha = 0.35f)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.size(56.dp)
    ) {
        Box(contentAlignment = Alignment.Center) { icon() }
    }
}

private data class Brick(val col: Int, val row: Int, val color: Color, var alive: Boolean = true)

@Composable
fun BreakoutGameScreen(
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
    val worldW = 720f
    val worldH = 960f
    val cols = 6
    val rows = 5
    val brickH = 42f
    val brickGap = 8f
    val brickW = (worldW - (cols + 1) * brickGap) / cols
    val paddleW = 148f
    val paddleY = worldH - 70f
    val ballR = 14f

    val rowColors = listOf(
        Color(0xFFEF4444),
        Color(0xFFF97316),
        Color(0xFFEAB308),
        Color(0xFF22C55E),
        Color(0xFF3B82F6)
    )

    fun makeBricks(): List<Brick> = buildList {
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                add(Brick(c, r, rowColors[r % rowColors.size], true))
            }
        }
    }

    var running by remember { mutableStateOf(false) }
    var gameOver by remember { mutableStateOf(false) }
    var paddleX by remember { mutableFloatStateOf(worldW / 2f) }
    var ballX by remember { mutableFloatStateOf(worldW / 2f) }
    var ballY by remember { mutableFloatStateOf(paddleY - 30f) }
    var ballVX by remember { mutableFloatStateOf(260f) }
    var ballVY by remember { mutableFloatStateOf(-430f) }
    var lives by remember { mutableIntStateOf(3) }
    var level by remember { mutableIntStateOf(1) }
    var score by remember { mutableIntStateOf(0) }
    var bestLocal by remember(highScore) { mutableIntStateOf(highScore) }
    val bricks = remember { mutableStateListOf<Brick>().apply { addAll(makeBricks()) } }

    fun resetBall() {
        ballX = paddleX
        ballY = paddleY - 30f
        val speedScale = (1f + (level - 1) * 0.12f).coerceAtMost(1.8f)
        ballVX = (if (Random.nextBoolean()) 260f else -260f) * speedScale
        ballVY = -430f * speedScale
    }

    fun startNewGame() {
        score = 0
        lives = 3
        level = 1
        bricks.clear()
        bricks.addAll(makeBricks())
        paddleX = worldW / 2f
        resetBall()
        gameOver = false
        running = true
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
                val dt = ((ns - lastNs) / 1_000_000_000f).coerceIn(0f, 0.04f)
                lastNs = ns

                ballX += ballVX * dt
                ballY += ballVY * dt

                if (ballX - ballR < 0f) { ballX = ballR; ballVX = abs(ballVX) }
                if (ballX + ballR > worldW) { ballX = worldW - ballR; ballVX = -abs(ballVX) }
                if (ballY - ballR < 0f) { ballY = ballR; ballVY = abs(ballVY) }

                // Paddle bounce
                if (ballVY > 0f && ballY + ballR >= paddleY && ballY - ballR <= paddleY + 24f &&
                    ballX in (paddleX - paddleW / 2f - 6f)..(paddleX + paddleW / 2f + 6f)
                ) {
                    ballY = paddleY - ballR
                    ballVY = -abs(ballVY)
                    val offset = (ballX - paddleX) / (paddleW / 2f)
                    ballVX = offset * 480f
                }

                // Brick hits
                for (i in bricks.indices) {
                    val b = bricks[i]
                    if (!b.alive) continue
                    val bx = brickGap + b.col * (brickW + brickGap)
                    val by = 70f + b.row * (brickH + brickGap)
                    if (ballX + ballR > bx && ballX - ballR < bx + brickW &&
                        ballY + ballR > by && ballY - ballR < by + brickH
                    ) {
                        bricks[i] = b.copy(alive = false)
                        ballVY = -ballVY
                        score += 10
                        if (score > bestLocal) bestLocal = score
                        break
                    }
                }

                // Next wave when cleared
                if (bricks.none { it.alive }) {
                    level++
                    bricks.clear()
                    bricks.addAll(makeBricks())
                    resetBall()
                }

                // Missed bottom
                if (ballY - ballR > worldH) {
                    lives--
                    if (lives <= 0) {
                        if (score > bestLocal) bestLocal = score
                        onSubmitScore(score)
                        gameOver = true
                        running = false
                    } else {
                        resetBall()
                    }
                }
            }
        }
    }

    val boardBg = if (extras.isDark) Color(0xFF111827) else Color(0xFFF1F5F9)

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "ব্রিক ব্রেকার 🧱",
            subtitleEn = "Drag Left/Right To Move Paddle",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = cs.primary
        )

        ScoreBar(score = score, best = maxOf(bestLocal, score))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "লেভেল: ${AgeRoutineEngine.toBanglaDigits(level)}",
                style = MaterialTheme.typography.labelLarge,
                color = cs.primary
            )
            Text(
                "লাইফ: ${"❤️".repeat(lives.coerceAtLeast(0))}",
                style = MaterialTheme.typography.labelLarge
            )
        }

        Surface(
            shape = RoundedCornerShape(26.dp),
            border = BorderStroke(2.5.dp, cs.primary.copy(alpha = 0.45f)),
            color = boardBg,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .pointerInput(Unit) {
                    detectDragGestures { change, drag ->
                        change.consume()
                        val deltaWorld = drag.x * (worldW / size.width.toFloat())
                        paddleX = (paddleX + deltaWorld).coerceIn(paddleW / 2f, worldW - paddleW / 2f)
                    }
                }
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val sx = size.width / worldW
                    val sy = size.height / worldH

                    bricks.forEach { b ->
                        if (!b.alive) return@forEach
                        val bx = brickGap + b.col * (brickW + brickGap)
                        val by = 70f + b.row * (brickH + brickGap)
                        drawRoundRect(
                            color = b.color,
                            topLeft = Offset(bx * sx, by * sy),
                            size = Size(brickW * sx, brickH * sy),
                            cornerRadius = CornerRadius(10f * sx, 10f * sy)
                        )
                    }

                    // Paddle
                    drawRoundRect(
                        color = if (extras.isDark) Color(0xFF38BDF8) else Color(0xFF0369A1),
                        topLeft = Offset((paddleX - paddleW / 2f) * sx, paddleY * sy),
                        size = Size(paddleW * sx, 22f * sy),
                        cornerRadius = CornerRadius(11f * sx, 11f * sy)
                    )

                    // Ball
                    drawCircle(
                        color = if (extras.isDark) Color(0xFFFDE047) else Color(0xFFEA580C),
                        radius = ballR * sx,
                        center = Offset(ballX * sx, ballY * sy)
                    )
                }

                if (!running || gameOver) {
                    GameOverlayPrompt(
                        title = if (gameOver) "গেম ওভার! স্কোর: ${AgeRoutineEngine.toBanglaDigits(score)}" else "ব্রিক ব্রেকার!",
                        subtitle = if (gameOver) "আবার খেলুন!" else "আঙুল দিয়ে ডানে-বামে টেনে প্যাডেল নাড়ান",
                        buttonLabel = if (gameOver) "আবার খেলুন 🔄" else "শুরু করুন ▶",
                        onClick = { startNewGame() }
                    )
                }
            }
        }
    }
}

@Composable
fun Game2048Screen(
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

    fun addRandomTile(grid: IntArray): IntArray {
        val empty = grid.indices.filter { grid[it] == 0 }
        if (empty.isEmpty()) return grid
        val copy = grid.copyOf()
        copy[empty.random()] = if (Random.nextFloat() < 0.9f) 2 else 4
        return copy
    }

    fun newGrid(): IntArray = addRandomTile(addRandomTile(IntArray(16)))

    fun slideLine(line: IntArray): Pair<IntArray, Int> {
        val nonZero = line.filter { it != 0 }.toMutableList()
        val out = mutableListOf<Int>()
        var gained = 0
        var i = 0
        while (i < nonZero.size) {
            if (i + 1 < nonZero.size && nonZero[i] == nonZero[i + 1]) {
                val merged = nonZero[i] * 2
                out.add(merged)
                gained += merged
                i += 2
            } else {
                out.add(nonZero[i])
                i++
            }
        }
        while (out.size < 4) out.add(0)
        return out.toIntArray() to gained
    }

    fun canMove(grid: IntArray): Boolean {
        if (grid.any { it == 0 }) return true
        for (r in 0 until 4) {
            for (c in 0 until 4) {
                val v = grid[r * 4 + c]
                if (c < 3 && grid[r * 4 + c + 1] == v) return true
                if (r < 3 && grid[(r + 1) * 4 + c] == v) return true
            }
        }
        return false
    }

    var board by remember { mutableStateOf(newGrid()) }
    var prevBoard by remember { mutableStateOf<IntArray?>(null) }
    var prevScore by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var bestLocal by remember(highScore) { mutableIntStateOf(highScore) }
    var gameOver by remember { mutableStateOf(false) }

    fun applyMove(dir: Dir) {
        if (gameOver) return
        val next = board.copyOf()
        var gained = 0
        for (k in 0 until 4) {
            val line = IntArray(4) { i ->
                when (dir) {
                    Dir.LEFT -> board[k * 4 + i]
                    Dir.RIGHT -> board[k * 4 + (3 - i)]
                    Dir.UP -> board[i * 4 + k]
                    Dir.DOWN -> board[(3 - i) * 4 + k]
                }
            }
            val (slid, g) = slideLine(line)
            gained += g
            for (i in 0 until 4) {
                val idx = when (dir) {
                    Dir.LEFT -> k * 4 + i
                    Dir.RIGHT -> k * 4 + (3 - i)
                    Dir.UP -> i * 4 + k
                    Dir.DOWN -> (3 - i) * 4 + k
                }
                next[idx] = slid[i]
            }
        }
        if (!next.contentEquals(board)) {
            prevBoard = board.copyOf()
            prevScore = score
            board = addRandomTile(next)
            score += gained
            if (score > bestLocal) {
                bestLocal = score
                onSubmitScore(score)
            }
            if (!canMove(board)) {
                gameOver = true
                onSubmitScore(score)
            }
        }
    }

    fun restart() {
        board = newGrid()
        prevBoard = null
        score = 0
        prevScore = 0
        gameOver = false
    }

    fun tileBg(v: Int): Color = when (v) {
        0 -> if (extras.isDark) Color(0xFF334155) else Color(0xFFE2E8F0)
        2 -> if (extras.isDark) Color(0xFF475569) else Color(0xFFFEF3C7)
        4 -> if (extras.isDark) Color(0xFF57534E) else Color(0xFFFDE68A)
        8 -> Color(0xFFFB923C)
        16 -> Color(0xFFF97316)
        32 -> Color(0xFFEF4444)
        64 -> Color(0xFFDC2626)
        128 -> Color(0xFFEAB308)
        256 -> Color(0xFFCA8A04)
        512 -> Color(0xFF10B981)
        1024 -> Color(0xFF0284C7)
        else -> Color(0xFF7C3AED)
    }

    fun tileFg(v: Int): Color = when {
        v == 0 -> Color.Transparent
        v <= 4 && !extras.isDark -> Color(0xFF334155)
        else -> Color.White
    }

    Column(modifier = Modifier.fillMaxSize()) {
        KidsTopBar(
            titleBn = "ম্যাজিক ২০৪৮ 🔢",
            subtitleEn = "Swipe To Merge Numbers!",
            onBack = onBack,
            stars = totalStars,
            isMuted = isMuted,
            onToggleMute = onToggleMute,
            onToggleDarkMode = onToggleDarkMode,
            accentColor = cs.primary
        )

        ScoreBar(score = score, best = maxOf(bestLocal, score))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            BounceSurface(
                onClick = {
                    prevBoard?.let {
                        board = it
                        score = prevScore
                        prevBoard = null
                        gameOver = false
                    }
                },
                color = cs.secondaryContainer,
                contentColor = cs.onSecondaryContainer,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                    Icon(Icons.Rounded.Undo, contentDescription = "আগের ধাপ", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("আনডু", fontWeight = FontWeight.Bold)
                }
            }
            BounceSurface(
                onClick = { restart() },
                color = cs.primaryContainer,
                contentColor = cs.onPrimaryContainer,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                    Icon(Icons.Rounded.Refresh, contentDescription = "নতুন খেলা", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("নতুন গেম", fontWeight = FontWeight.Bold)
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = if (extras.isDark) Color(0xFF1E293B) else Color(0xFFCBD5E1),
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .pointerInput(gameOver) {
                        var dx = 0f
                        var dy = 0f
                        detectDragGestures(
                            onDragStart = { dx = 0f; dy = 0f },
                            onDragEnd = {
                                if (abs(dx) > abs(dy)) {
                                    if (dx > 28f) applyMove(Dir.RIGHT) else if (dx < -28f) applyMove(Dir.LEFT)
                                } else {
                                    if (dy > 28f) applyMove(Dir.DOWN) else if (dy < -28f) applyMove(Dir.UP)
                                }
                            },
                            onDrag = { change, amount ->
                                change.consume()
                                dx += amount.x
                                dy += amount.y
                            }
                        )
                    }
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        for (r in 0 until 4) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                for (c in 0 until 4) {
                                    val v = board[r * 4 + c]
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = tileBg(v),
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxSize()
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            if (v > 0) {
                                                Text(
                                                    text = "$v",
                                                    fontFamily = BalooDa2FontFamily,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    fontSize = when {
                                                        v >= 1024 -> 22.sp
                                                        v >= 128 -> 26.sp
                                                        else -> 32.sp
                                                    },
                                                    color = tileFg(v)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (gameOver) {
                        GameOverlayPrompt(
                            title = "গেম ওভার! স্কোর: ${AgeRoutineEngine.toBanglaDigits(score)}",
                            subtitle = "আবার নতুন করে শুরু করুন!",
                            buttonLabel = "আবার খেলুন 🔄",
                            onClick = { restart() }
                        )
                    }
                }
            }
        }

        // Compact arrow buttons as backup for swipe
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 14.dp, start = 16.dp, end = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DpadButton(onClick = { applyMove(Dir.LEFT) }) {
                Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = "বামে")
            }
            DpadButton(onClick = { applyMove(Dir.UP) }) {
                Icon(Icons.Rounded.KeyboardArrowUp, contentDescription = "উপরে")
            }
            DpadButton(onClick = { applyMove(Dir.DOWN) }) {
                Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = "নিচে")
            }
            DpadButton(onClick = { applyMove(Dir.RIGHT) }) {
                Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = "ডানে")
            }
        }
    }
}
