package com.example.android_google

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.android_google.ui.theme.AndroidgoogleTheme


@Composable
fun TextUnit(title: String, description: String, color: Color, modifier: Modifier) {
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.background(color).padding(16.dp).fillMaxSize()
    ) {
        Text(title, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
        Text(description)
    }
}

@Composable
fun Quadrant(modifier: Modifier) {
    Column(verticalArrangement = Arrangement.Center, modifier = modifier.fillMaxHeight()) {
        Row(horizontalArrangement = Arrangement.Center, modifier = modifier
            .fillMaxWidth()
            .weight(1f)) {
            TextUnit("Text composable", "Displays text and follows the recommended Material Design guidelines.",
                Color(0xFFEADDFF),
                modifier = modifier.weight(1f))
            TextUnit("Image composable", "Creates a composable that lays out and draws a given Painter class object.",
                Color(0xFFD0BCFF),
                modifier = modifier.weight(1f))
        }

        Row(horizontalArrangement = Arrangement.Center, modifier = modifier
            .fillMaxWidth()
            .weight(1f)) {
            TextUnit("Row composable", "A layout composable that places its children in a horizontal sequence.",
                Color(0xFFB69DF8),
                modifier = modifier.weight(1f))
            TextUnit("Column composable", "A layout composable that places its children in a vertical sequence.",
                Color(0xFFF6EDFF),
                modifier = modifier.weight(1f))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun QuadrantPreview() {
    AndroidgoogleTheme {
        Scaffold { innerPadding ->
            Quadrant(modifier = Modifier.padding(innerPadding))
        }
    }
}