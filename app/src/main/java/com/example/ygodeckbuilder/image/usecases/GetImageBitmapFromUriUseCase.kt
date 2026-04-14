package com.example.ygodeckbuilder.image.usecases

import android.graphics.Bitmap
import android.net.Uri

interface GetImageBitmapFromUriUseCase {

    operator fun invoke(uri: Uri): Bitmap?
}