package com.example.ygodeckbuilder.uri

interface UriFactory {
    suspend fun createGalleryImageUri(): String
}