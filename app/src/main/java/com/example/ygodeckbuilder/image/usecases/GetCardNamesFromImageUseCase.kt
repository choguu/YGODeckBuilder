package com.example.ygodeckbuilder.image.usecases

import android.net.Uri

interface GetCardNamesFromImageUseCase {

    suspend operator fun invoke(imageUri: Uri): List<String>?
}