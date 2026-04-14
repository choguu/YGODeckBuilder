package com.example.ygodeckbuilder.ai.entities

data class OpenAITextRequest(
    val model: String, // e.g., "gpt-4o-mini" or "gpt-5"
    val input: Any,
    val max_output_tokens: Int? = null,
    val temperature: Double? = null
)