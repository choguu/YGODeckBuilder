package com.example.ygodeckbuilder.image.usecases.internal

import android.content.Context
import android.net.Uri
import com.example.ygodeckbuilder.image.usecases.DownloadImageUseCase
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.net.URL
import javax.inject.Inject

class DownloadImageUseCaseImpl @Inject constructor(
    @ApplicationContext private val context: Context,
): DownloadImageUseCase {

    override suspend fun invoke(url: String): Uri = withContext(Dispatchers.IO) {
        val file = File(context.filesDir, System.currentTimeMillis().toString())
        downloadImageToFile(url, file)
        Uri.fromFile(file)
    }

    private fun downloadImageToFile(url: String, file: File) {
        URL(url).openStream().use { inputStream ->
            file.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }
    }
}