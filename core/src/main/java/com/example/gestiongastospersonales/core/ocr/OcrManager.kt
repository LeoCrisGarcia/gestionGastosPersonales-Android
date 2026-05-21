package com.example.gestiongastospersonales.core.ocr

import android.graphics.Bitmap
import com.google.android.gms.tasks.Tasks
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OcrManager @Inject constructor() {

    private val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    suspend fun extractText(bitmap: Bitmap): Result<String> {
        return try {
            val image = InputImage.fromBitmap(bitmap, 0)
            val result = Tasks.await(recognizer.process(image))
            Result.success(result.text)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun parseAmount(text: String): Double? {
        val amountRegex = Regex(
            """(?:total|importe|monto|s/\.|s/|soles|usd|\$)\s*([\d,.]+)""",
            RegexOption.IGNORE_CASE,
        )
        return amountRegex.findAll(text)
            .mapNotNull { it.groupValues[1].replace(",", "").toDoubleOrNull() }
            .toList()
            .maxOrNull()
    }
}
