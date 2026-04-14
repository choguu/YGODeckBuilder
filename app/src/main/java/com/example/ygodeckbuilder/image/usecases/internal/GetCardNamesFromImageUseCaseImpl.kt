package com.example.ygodeckbuilder.image.usecases.internal

import android.net.Uri
import com.example.ygodeckbuilder.cardinfo.api.usecases.GetAndCacheAllExistingCardNamesUseCase
import com.example.ygodeckbuilder.cardinfo.api.usecases.GetAndCacheAllExistingCardsUseCase
import com.example.ygodeckbuilder.image.usecases.GetCardNamesFromImageUseCase
import com.example.ygodeckbuilder.image.usecases.GetTextFromImageUseCase
import javax.inject.Inject

class GetCardNamesFromImageUseCaseImpl @Inject constructor(
//    private val getAndCacheAllExistingCardNamesUseCase: GetAndCacheAllExistingCardNamesUseCase,
    private val getAndCacheAllExistingCardsUseCase: GetAndCacheAllExistingCardsUseCase,
    private val getTextFromImageUseCase: GetTextFromImageUseCase,
) : GetCardNamesFromImageUseCase {

    override suspend fun invoke(imageUri: Uri): List<String>? {
        val allCardNames = getAndCacheAllExistingCardsUseCase().map { it.name }
        val textFromImage = getTextFromImageUseCase(imageUri)?.split("\n")
        val intersection = textFromImage?.filter { a ->
            allCardNames.any { b -> a.equals(b, ignoreCase = true) }
        } ?.toList()
        return intersection
    }
}
