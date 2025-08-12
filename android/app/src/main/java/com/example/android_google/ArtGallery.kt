package com.example.android_google

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.android_google.ui.theme.AndroidgoogleTheme

@Composable
fun ArtGallery(modifier: Modifier) {
    val image = painterResource(R.drawable.androidparty)

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier
        .fillMaxSize()
        .padding(8.dp)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center,
            modifier = modifier
                .padding(24.dp)
        ) {
            Image(painter = image, null, contentScale = ContentScale.Inside)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtGalleryPreview() {
    AndroidgoogleTheme {
        Scaffold { innerPadding ->
            ArtGallery(modifier = Modifier.padding(innerPadding))
        }
    }
}