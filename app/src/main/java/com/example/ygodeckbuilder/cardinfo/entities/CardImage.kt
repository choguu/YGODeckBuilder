package com.example.ygodeckbuilder.cardinfo.entities

import android.net.Uri

data class CardImage(
    val id: Long,
    val url: String,
    val smallUrl: String,
    val croppedUrl: String
)
