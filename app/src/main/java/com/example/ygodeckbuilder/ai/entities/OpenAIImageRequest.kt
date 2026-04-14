package com.example.ygodeckbuilder.ai.entities

data class OpenAIImageRequest(
    val model: String = "gpt-image-1",
    val prompt: String,
    val size: String? = "1024x1024",
    val quality: String? = null,
    val style: String? = null,
)
