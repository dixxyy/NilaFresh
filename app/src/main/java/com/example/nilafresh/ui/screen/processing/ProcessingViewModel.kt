package com.example.nilafresh.ui.screen.processing

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import com.example.nilafresh.FishFreshnessClassifier
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProcessingViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val classifier =
        FishFreshnessClassifier(application)

    suspend fun classify(
        bitmap: Bitmap
    ): Result<FishFreshnessClassifier.Prediction> {

        return try {
            val prediction = withContext(Dispatchers.Default) {
                classifier.classify(bitmap)
            }

            Result.success(prediction)

        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }

    override fun onCleared() {
        classifier.close()
        super.onCleared()
    }
}