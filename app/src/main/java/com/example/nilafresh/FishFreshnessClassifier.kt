package com.example.nilafresh

import android.content.Context
import android.graphics.Bitmap
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.channels.FileChannel

class FishFreshnessClassifier(
    private val context: Context
) {

    companion object {
        private const val MODEL_NAME = "efficientnetb0_fish_freshness.tflite"
        private const val INPUT_SIZE = 224
        private const val NUM_CLASSES = 3

        private val CLASS_NAMES = arrayOf(
            "Sangat Segar",
            "Segar",
            "Tidak Segar"
        )
    }

    private val interpreter: Interpreter by lazy {
        Interpreter(loadModelFile())
    }

    private fun loadModelFile(): ByteBuffer {
        val fileDescriptor =
            context.assets.openFd(MODEL_NAME)

        val inputStream =
            FileInputStream(fileDescriptor.fileDescriptor)

        val fileChannel =
            inputStream.channel

        val startOffset =
            fileDescriptor.startOffset

        val declaredLength =
            fileDescriptor.declaredLength

        return fileChannel.map(
            FileChannel.MapMode.READ_ONLY,
            startOffset,
            declaredLength
        )
    }

    fun classify(bitmap: Bitmap): Prediction {

        val resizedBitmap = Bitmap.createScaledBitmap(
            bitmap,
            INPUT_SIZE,
            INPUT_SIZE,
            true
        )

        val inputBuffer = ByteBuffer.allocateDirect(
            1 * INPUT_SIZE * INPUT_SIZE * 3 * 4
        ).apply {
            order(ByteOrder.nativeOrder())
        }

        for (y in 0 until INPUT_SIZE) {
            for (x in 0 until INPUT_SIZE) {

                val pixel = resizedBitmap.getPixel(x, y)

                val red = android.graphics.Color.red(pixel)
                val green = android.graphics.Color.green(pixel)
                val blue = android.graphics.Color.blue(pixel)

                inputBuffer.putFloat(red.toFloat())
                inputBuffer.putFloat(green.toFloat())
                inputBuffer.putFloat(blue.toFloat())
            }
        }

        inputBuffer.rewind()

        val output =
            Array(1) {
                FloatArray(NUM_CLASSES)
            }

        interpreter.run(
            inputBuffer,
            output
        )

        val probabilities = output[0]

        var maxIndex = 0

        for (i in 1 until NUM_CLASSES) {
            if (probabilities[i] > probabilities[maxIndex]) {
                maxIndex = i
            }
        }

        return Prediction(
            classIndex = maxIndex,
            className = CLASS_NAMES[maxIndex],
            confidence = probabilities[maxIndex]
        )
    }

    fun close() {
        interpreter.close()
    }

    data class Prediction(
        val classIndex: Int,
        val className: String,
        val confidence: Float
    )
}