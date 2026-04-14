package com.example.ygodeckbuilder.ai.entities

data class OpenAIImageResponse(
    val data: List<ImageData>
)

data class ImageData(
    val url: String
)
