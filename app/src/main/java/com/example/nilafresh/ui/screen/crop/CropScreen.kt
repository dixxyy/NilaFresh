package com.example.nilafresh.ui.screen.crop

import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTransformGestures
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nilafresh.ui.theme.Teal
import kotlin.math.max

@Composable
fun CropScreen(
    imageUri: Uri?,
    onCropConfirmed: (Bitmap) -> Unit,
    onBack: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current

    var originalBitmap by remember {
        mutableStateOf<Bitmap?>(null)
    }

    var offsetX by remember {
        mutableFloatStateOf(0f)
    }

    var offsetY by remember {
        mutableFloatStateOf(0f)
    }

    var scale by remember {
        mutableFloatStateOf(1f)
    }

    var cropViewSize by remember {
        mutableIntStateOf(0)
    }

    LaunchedEffect(imageUri) {
        if (imageUri == null) return@LaunchedEffect

        try {
            val bitmap = loadBitmapCorrectOrientation(
                context,
                imageUri
            )

            originalBitmap = bitmap

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Black
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 18.dp,
                        vertical = 24.dp
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(44.dp)
                ) {
                    Text(
                        text = "←",
                        color = Color.White,
                        fontSize = 28.sp
                    )
                }

                Spacer(
                    modifier = Modifier.width(10.dp)
                )

                Column {
                    Text(
                        text = "Sesuaikan Foto",
                        color = Color.White,
                        fontSize = 20.sp
                    )

                    Text(
                        text = "Posisikan mata ikan di dalam area",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 12.sp
                    )
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.Center
            ) {

                if (originalBitmap != null) {

                    val bitmap = originalBitmap!!

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                            .clip(
                                RoundedCornerShape(24.dp)
                            )
                            .onSizeChanged { size ->
                                cropViewSize = size.width
                            }
                            .pointerInput(Unit) {
                                detectTransformGestures {
                                        _,
                                        pan,
                                        zoom,
                                        _ ->

                                    val newScale = (scale * zoom)
                                        .coerceIn(1f, 4f)

                                    val boxSize =
                                        size.width.toFloat()

                                    val imageWidth =
                                        boxSize * newScale

                                    val imageHeight =
                                        boxSize * newScale

                                    val maxOffsetX =
                                        max(
                                            0f,
                                            (imageWidth - boxSize) / 2f
                                        )

                                    val maxOffsetY =
                                        max(
                                            0f,
                                            (imageHeight - boxSize) / 2f
                                        )

                                    scale = newScale

                                    offsetX = (offsetX + pan.x)
                                        .coerceIn(
                                            -maxOffsetX,
                                            maxOffsetX
                                        )

                                    offsetY = (offsetY + pan.y)
                                        .coerceIn(
                                            -maxOffsetY,
                                            maxOffsetY
                                        )
                                }
                            }
                    ) {

                        Image(
                            bitmap = bitmap.asImageBitmap(),
                            contentDescription = "Foto mata ikan",
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = scale
                                    scaleY = scale
                                    translationX = offsetX
                                    translationY = offsetY
                                },
                            contentScale = ContentScale.Crop
                        )

                        // Visual guide lingkaran mata ikan
                        Box(
                            modifier = Modifier
                                .size(150.dp)
                                .align(Alignment.Center)
                                .border(
                                    width = 2.dp,
                                    color = Color.White.copy(alpha = 0.9f),
                                    shape = RoundedCornerShape(100.dp)
                                )
                        )

                        // Crop guide
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .border(
                                    width = 2.dp,
                                    color = Color.White,
                                    shape = RoundedCornerShape(24.dp)
                                )
                        )

                        Text(
                            text = "Posisikan mata ikan di dalam lingkaran",
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 16.dp),
                            color = Color.White,
                            fontSize = 12.sp
                        )
                    }

                } else {

                    Text(
                        text = "Memuat foto...",
                        color = Color.White,
                        fontSize = 15.sp
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.Black.copy(alpha = 0.95f)
                    )
                    .padding(
                        horizontal = 20.dp,
                        vertical = 20.dp
                    )
            ) {

                Text(
                    text = "Pastikan mata ikan terlihat jelas dan berada di area tengah.",
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.White.copy(alpha = 0.75f),
                    fontSize = 12.sp
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                Button(
                    onClick = {
                        val bitmap = originalBitmap

                        if (bitmap != null && cropViewSize > 0) {

                            val cropped = createTransformedCrop(
                                bitmap = bitmap,
                                scale = scale,
                                offsetX = offsetX,
                                offsetY = offsetY,
                                viewSize = cropViewSize
                            )

                            onCropConfirmed(cropped)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Teal
                    )
                ) {
                    Text(
                        text = "Gunakan Foto",
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}