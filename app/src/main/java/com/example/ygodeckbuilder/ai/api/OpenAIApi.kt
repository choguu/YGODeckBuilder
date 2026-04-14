package com.example.ygodeckbuilder.ai.api

import com.example.ygodeckbuilder.ai.entities.OpenAIImageRequest
import com.example.ygodeckbuilder.ai.entities.OpenAIImageResponse
import com.example.ygodeckbuilder.ai.entities.OpenAITextRequest
import com.example.ygodeckbuilder.ai.entities.OpenAITextResponse
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface OpenAIApi {

    @Headers("Content-Type: application/json")
    @POST("v1/responses")
    suspend fun generateText(
        @Body request: OpenAITextRequest
    ): OpenAITextResponse

    @Headers("Content-Type: application/json")
    @POST("v1/images/generations")
    suspend fun generateImage(
        @Body request: OpenAIImageRequest
    ): OpenAIImageResponse
}
