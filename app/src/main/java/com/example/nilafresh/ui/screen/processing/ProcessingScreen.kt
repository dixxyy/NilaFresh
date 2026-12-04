package com.example.nilafresh.ui.screen.processing

import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nilafresh.FishFreshnessClassifier
import com.example.nilafresh.ui.theme.Teal
import com.example.nilafresh.ui.theme.TealLight

@Composable
fun ProcessingScreen(
    imageBitmap: Bitmap?,
    onPredictionReady: (
        FishFreshnessClassifier.Prediction
    ) -> Unit
) {
    val processingViewModel: ProcessingViewModel = viewModel()

    LaunchedEffect(imageBitmap) {

        if (imageBitmap == null) {
            return@LaunchedEffect
        }

        val result =
            processingViewModel.classify(imageBitmap)

        result.onSuccess { prediction ->
            onPredictionReady(prediction)
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(CircleShape)
                    .background(TealLight),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "N",
                    color = Teal,
                    fontSize = 28.sp
                )
            }

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            CircularProgressIndicator(
                modifier = Modifier.size(32.dp),
                color = Teal
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Text(
                text = "Menganalisis...",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "NilaFresh sedang memproses gambar",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}