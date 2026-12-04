package com.example.nilafresh.ui.screen.crop

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Paint
import android.net.Uri
import androidx.exifinterface.media.ExifInterface
import kotlin.math.max
import kotlin.math.min

fun createCenterCrop(
    bitmap: Bitmap
): Bitmap {
    val width = bitmap.width
    val height = bitmap.height
    val cropSize = min(width, height)

    val left = (width - cropSize) / 2
    val top = (height - cropSize) / 2

    return Bitmap.createBitmap(
        bitmap,
        left,
        top,
        cropSize,
        cropSize
    )
}

fun createTransformedCrop(
    bitmap: Bitmap,
    scale: Float,
    offsetX: Float,
    offsetY: Float,
    viewSize: Int
): Bitmap {

    if (viewSize <= 0) {
        return createCenterCrop(bitmap)
    }

    val bitmapWidth = bitmap.width.toFloat()
    val bitmapHeight = bitmap.height.toFloat()
    val cropSize = viewSize.toFloat()

    // Skala dasar agar gambar memenuhi area crop
    val baseScale = max(
        cropSize / bitmapWidth,
        cropSize / bitmapHeight
    )

    val totalScale = baseScale * scale

    // Ukuran gambar setelah ContentScale.Crop + zoom
    val displayedWidth = bitmapWidth * totalScale
    val displayedHeight = bitmapHeight * totalScale

    // Posisi awal gambar di tengah box
    val imageLeft =
        (cropSize - displayedWidth) / 2f + offsetX

    val imageTop =
        (cropSize - displayedHeight) / 2f + offsetY

    // Tentukan bagian bitmap yang terlihat di dalam box
    val sourceLeft =
        ((-imageLeft) / totalScale)
            .coerceIn(
                0f,
                max(0f, bitmapWidth - cropSize / totalScale)
            )

    val sourceTop =
        ((-imageTop) / totalScale)
            .coerceIn(
                0f,
                max(0f, bitmapHeight - cropSize / totalScale)
            )

    val sourceSize =
        min(
            cropSize / totalScale,
            min(bitmapWidth, bitmapHeight)
        )

    val sourceRect = android.graphics.Rect(
        sourceLeft.toInt(),
        sourceTop.toInt(),
        (sourceLeft + sourceSize).toInt(),
        (sourceTop + sourceSize).toInt()
    )

    val outputBitmap = Bitmap.createBitmap(
        viewSize,
        viewSize,
        Bitmap.Config.ARGB_8888
    )

    val canvas = Canvas(outputBitmap)

    val destinationRect = android.graphics.Rect(
        0,
        0,
        viewSize,
        viewSize
    )

    val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    paint.isFilterBitmap = true

    canvas.drawBitmap(
        bitmap,
        sourceRect,
        destinationRect,
        paint
    )

    return outputBitmap
}

fun loadBitmapCorrectOrientation(
    context: Context,
    uri: Uri
): Bitmap? {

    val inputStream =
        context.contentResolver.openInputStream(uri)
            ?: return null

    val bitmap = inputStream.use {
        BitmapFactory.decodeStream(it)
    } ?: return null

    val exifInputStream =
        context.contentResolver.openInputStream(uri)
            ?: return bitmap

    val orientation =
        exifInputStream.use {
            ExifInterface(it).getAttributeInt(
                ExifInterface.TAG_ORIENTATION,
                ExifInterface.ORIENTATION_NORMAL
            )
        }

    val matrix = Matrix()

    when (orientation) {

        ExifInterface.ORIENTATION_ROTATE_90 ->
            matrix.postRotate(90f)

        ExifInterface.ORIENTATION_ROTATE_180 ->
            matrix.postRotate(180f)

        ExifInterface.ORIENTATION_ROTATE_270 ->
            matrix.postRotate(270f)

        ExifInterface.ORIENTATION_FLIP_HORIZONTAL ->
            matrix.preScale(-1f, 1f)

        ExifInterface.ORIENTATION_FLIP_VERTICAL ->
            matrix.preScale(1f, -1f)

        ExifInterface.ORIENTATION_TRANSPOSE -> {
            matrix.setRotate(90f)
            matrix.postScale(-1f, 1f)
        }

        ExifInterface.ORIENTATION_TRANSVERSE -> {
            matrix.setRotate(270f)
            matrix.postScale(-1f, 1f)
        }

        ExifInterface.ORIENTATION_NORMAL ->
            return bitmap
    }

    return Bitmap.createBitmap(
        bitmap,
        0,
        0,
        bitmap.width,
        bitmap.height,
        matrix,
        true
    )
}