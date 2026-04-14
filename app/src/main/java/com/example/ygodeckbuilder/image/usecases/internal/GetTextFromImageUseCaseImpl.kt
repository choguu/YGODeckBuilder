package com.example.ygodeckbuilder.image.usecases.internal

import android.net.Uri
import com.example.ygodeckbuilder.image.usecases.GetImageBitmapFromUriUseCase
import com.example.ygodeckbuilder.image.usecases.GetTextFromImageUseCase
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class GetTextFromImageUseCaseImpl @Inject constructor(
    private val getImageBitmapFromUriUseCase: GetImageBitmapFromUriUseCase,
) : GetTextFromImageUseCase {

    override suspend fun invoke(uri: Uri): String? {
        val bitmap = getImageBitmapFromUriUseCase(uri) ?: return null

        return suspendCancellableCoroutine { continuation ->
            val image = InputImage.fromBitmap(bitmap, 0)
            val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

            recognizer.process(image)
                .addOnSuccessListener { text ->
                    continuation.resume(text.text)
                }
                .addOnFailureListener { exception ->
                    continuation.resumeWithException(exception)
                }
        }
    }
}