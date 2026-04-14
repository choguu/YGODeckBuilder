package com.example.ygodeckbuilder.image.usecases

import android.net.Uri

interface DownloadImageUseCase {
    suspend operator fun invoke(url: String): Uri
}
