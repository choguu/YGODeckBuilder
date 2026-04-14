package com.example.ygodeckbuilder.ai.repository

import com.example.ygodeckbuilder.ai.entities.OpenAIImageRequest
import com.example.ygodeckbuilder.ai.entities.OpenAIImageResponse
import com.example.ygodeckbuilder.ai.entities.OpenAITextRequest

interface OpenAIApiRepository {

    suspend fun generateText(request: OpenAITextRequest): String?

    suspend fun generateImage(request: OpenAIImageRequest): OpenAIImageResponse?
}
