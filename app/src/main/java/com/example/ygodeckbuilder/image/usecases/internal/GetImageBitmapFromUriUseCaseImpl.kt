package com.example.ygodeckbuilder.image.usecases.internal

import android.content.ContentResolver
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import com.example.ygodeckbuilder.image.usecases.GetImageBitmapFromUriUseCase
import java.io.InputStream
import javax.inject.Inject

class GetImageBitmapFromUriUseCaseImpl @Inject constructor(
    private val contentResolver: ContentResolver,
): GetImageBitmapFromUriUseCase {

    override fun invoke(uri: Uri): Bitmap? {
        return try {
            val inputStream: InputStream? = contentResolver.openInputStream(uri)
            BitmapFactory.decodeStream(inputStream).also {
                inputStream?.close()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}