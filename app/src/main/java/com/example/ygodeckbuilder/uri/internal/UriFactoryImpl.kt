package com.example.ygodeckbuilder.uri.internal

import android.content.ContentResolver
import android.content.ContentValues
import android.provider.MediaStore
import com.example.ygodeckbuilder.uri.UriFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UriFactoryImpl @Inject constructor(
    private val contentResolver: ContentResolver,
) : UriFactory {

    override suspend fun createGalleryImageUri() =
        withContext(Dispatchers.IO) {
            val nowMilliseconds = System.currentTimeMillis()
            val imageName = nowMilliseconds.toString()
            val collection = MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            val imageValues = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, "$imageName.jpg")
                put(MediaStore.Images.Media.MIME_TYPE, MIME_TYPE_JPG)
                put(MediaStore.Images.Media.DATE_ADDED, nowMilliseconds)
                put(MediaStore.Images.Media.DATE_MODIFIED, nowMilliseconds)
                put(MediaStore.Images.Media.DATE_TAKEN, nowMilliseconds)
            }
            val newImageUri = contentResolver.insert(collection, imageValues)
            newImageUri.toString()
        }


    companion object {
        private const val MIME_TYPE_JPG = "image/jpg"
    }
}