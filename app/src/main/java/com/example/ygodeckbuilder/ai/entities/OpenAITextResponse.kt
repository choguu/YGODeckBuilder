package com.example.ygodeckbuilder.ai.entities

data class OpenAITextResponse(
    val id: String,
    val output_text: String? = null,
    val output: List<ResponseMessage>? = null
) {
    fun text(): String? {
        if (!output_text.isNullOrBlank()) return output_text
        val contents = output?.firstOrNull()?.content.orEmpty()
        return contents.firstOrNull { it.type == "output_text" }?.text
    }
}

data class ResponseMessage(
    val id: String? = null,
    val type: String? = null,               // "message"
    val role: String? = null,               // "assistant"
    val content: List<ResponseContent> = emptyList()
)

data class ResponseContent(
    val type: String,                       // "output_text" | others
    val text: String? = null
)
