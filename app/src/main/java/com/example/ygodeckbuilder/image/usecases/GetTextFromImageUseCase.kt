package com.example.ygodeckbuilder.image.usecases

import android.net.Uri

interface GetTextFromImageUseCase {
    suspend operator fun invoke(uri: Uri): String?
}