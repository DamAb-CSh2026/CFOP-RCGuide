package com.guide.cfopguide.ui

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("cfop_timer", Context.MODE_PRIVATE)

    // --- Состояния ---
    var scramble by remember { mutableStateOf(generateScramble()) }
    var timeMs by remember { mutableStateOf(0L) }
    var isRunning by remember { mutableStateOf(false) }

    // Загружаем сохранённые данные
    var bestTimeMs by remember { mutableStateOf(prefs.getLong("best_time", 0L)) }
    var lastTimes by remember {
        mutableStateOf<List<Long>>(
            prefs.getString("last_times", "")?.split(",")?.filter { it.isNotEmpty() }?.map { it.toLong() } ?: emptyList()
        )
    }

    // Таймер
    LaunchedEffect(isRunning) {
        if (isRunning) {
            val startTime = System.currentTimeMillis() - timeMs
            while (isRunning) {
                timeMs = System.currentTimeMillis() - startTime
                delay(10)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Таймер") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    // Кнопка сброса статистики
                    IconButton(onClick = {
                        bestTimeMs = 0L
                        lastTimes = emptyList()
                        prefs.edit().clear().apply()
                        scramble = generateScramble()
                        timeMs = 0L
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = "Сбросить статистику")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // --- Скрамбл ---
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Скрамбл:", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(scramble, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                }
            }

            // Кнопка обновления скрамбла
            IconButton(onClick = { if (!isRunning) { scramble = generateScramble(); timeMs = 0L } }) {
                Icon(Icons.Default.Refresh, contentDescription = "Новый скрамбл")
            }

            // --- Таймер ---
            Box(
                modifier = Modifier
                    .size(220.dp)
                    .background(
                        color = if (isRunning) MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) else Color.Transparent,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .pointerInput(isRunning) {
                        detectTapGestures(
                            onLongPress = {
                                isRunning = false
                                timeMs = 0L
                            },
                            onTap = {
                                if (!isRunning) {
                                    isRunning = true
                                } else {
                                    isRunning = false
                                    // Сохраняем результат
                                    if (bestTimeMs == 0L || timeMs < bestTimeMs) {
                                        bestTimeMs = timeMs
                                        prefs.edit().putLong("best_time", bestTimeMs).apply()
                                    }
                                    // Сохраняем последние 5
                                    val newTimes = (lastTimes + timeMs).takeLast(5)
                                    lastTimes = newTimes
                                    prefs.edit().putString("last_times", newTimes.joinToString(",")).apply()
                                }
                            }
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = formatTime(timeMs),
                    fontSize = 56.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isRunning) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onBackground
                )
            }

            // --- Статистика ---
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    StatItem(label = "Лучшее", value = formatTime(bestTimeMs))
                    StatItem(label = "Среднее (5)", value = formatAverage(lastTimes))
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Последние 5 результатов (мелким шрифтом)
                if (lastTimes.isNotEmpty()) {
                    Text(
                        text = "Последние: " + lastTimes.reversed().joinToString(" | ") { formatTime(it) },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Нажмите на таймер для старта/остановки\nУдерживайте для сброса текущего времени",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun StatItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
    }
}

// --- Вспомогательные функции ---

fun formatTime(ms: Long): String {
    if (ms == 0L) return "-"
    val totalSeconds = ms / 1000.0
    val minutes = (totalSeconds / 60).toInt()
    val seconds = totalSeconds % 60
    return if (minutes > 0) {
        String.format(Locale.US, "%d:%05.2f", minutes, seconds)
    } else {
        String.format(Locale.US, "%.2f", seconds)
    }
}

fun formatAverage(times: List<Long>): String {
    if (times.isEmpty()) return "-"
    // Отбрасываем лучший и худший (как в WCA ao5), если есть 5 результатов
    val validTimes = if (times.size >= 5) {
        times.sorted().subList(1, 4) // берем 3 средних из 5
    } else {
        times
    }
    val avg = validTimes.average().toLong()
    return formatTime(avg)
}

fun generateScramble(): String {
    val faces = listOf("R", "L", "U", "D", "F", "B")
    val modifiers = listOf("", "'", "2")
    val scramble = mutableListOf<String>()
    var lastFace = ""
    repeat(20) {
        var face: String
        do {
            face = faces.random()
        } while (face == lastFace)
        lastFace = face
        scramble.add(face + modifiers.random())
    }
    return scramble.joinToString(" ")
}