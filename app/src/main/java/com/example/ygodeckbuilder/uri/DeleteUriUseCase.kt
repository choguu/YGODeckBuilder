package com.example.ygodeckbuilder.uri

import android.net.Uri

interface DeleteUriUseCase {
    suspend operator fun invoke(uri: Uri)
}