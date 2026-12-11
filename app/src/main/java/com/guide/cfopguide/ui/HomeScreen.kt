package com.guide.cfopguide.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onOpenStage: (String) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CFOP Guide") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                actions = {
                    IconButton(onClick = { onOpenStage("About") }) {
                        Icon(Icons.Filled.Info, contentDescription = "О программе")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Выберите этап сборки",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Button(onClick = { onOpenStage("Cross") }, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Text("Cross (крест)", style = MaterialTheme.typography.titleMedium)
            }
            Button(onClick = { onOpenStage("F2L") }, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Text("F2L (первые два слоя)", style = MaterialTheme.typography.titleMedium)
            }
            Button(onClick = { onOpenStage("OLL") }, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Text("OLL (ориентация последнего слоя)", style = MaterialTheme.typography.titleMedium)
            }
            Button(onClick = { onOpenStage("PLL") }, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Text("PLL (перестановка последнего слоя)", style = MaterialTheme.typography.titleMedium)
            }
            Button(onClick = { onOpenStage("Notation") }, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Text("Обозначения движений", style = MaterialTheme.typography.titleMedium)
            }
            Button(onClick = { onOpenStage("Timer") }, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Text("Таймер сборки", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}