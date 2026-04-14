package com.example.ygodeckbuilder.ai.repository.internal

import android.util.Log
import com.example.ygodeckbuilder.ai.api.OpenAIApi
import com.example.ygodeckbuilder.ai.entities.OpenAIImageRequest
import com.example.ygodeckbuilder.ai.entities.OpenAIImageResponse
import com.example.ygodeckbuilder.ai.entities.OpenAITextRequest
import com.example.ygodeckbuilder.ai.repository.OpenAIApiRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OpenAIApiRepositoryImpl @Inject constructor(
    private val openAIApi: OpenAIApi,
) : OpenAIApiRepository {

    override suspend fun generateText(request: OpenAITextRequest): String? {
        return try {
            openAIApi.generateText(
                request = request,
            ).text()
        } catch (e: Exception) {
            Log.e("DOGU", "[OpenAIRepositoryImpl] generateText failed for request=$request.", e)
            null
        }
    }

    override suspend fun generateImage(request: OpenAIImageRequest): OpenAIImageResponse? {
        return try {
            openAIApi.generateImage(
                request = request,
            )
        } catch (e: Exception) {
            Log.e("DOGU", "[OpenAIRepositoryImpl] generateImage failed for request=$request.", e)
            null
        }
    }
}
