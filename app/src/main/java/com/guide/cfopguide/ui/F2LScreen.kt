// F2LScreen.kt
package com.guide.cfopguide.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.guide.cfopguide.data.CfopData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun F2LScreen(onBack: () -> Unit) {
    val cases = CfopData.f2lCases

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("F2L — ${cases.size} случаев") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(cases) { case ->
                CfopCard(case = case)
            }
        }
    }
}