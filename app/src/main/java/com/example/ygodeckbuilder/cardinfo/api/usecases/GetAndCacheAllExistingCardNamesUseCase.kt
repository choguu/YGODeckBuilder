package com.example.ygodeckbuilder.cardinfo.api.usecases

interface GetAndCacheAllExistingCardNamesUseCase {

    suspend operator fun invoke(): List<String>
}
