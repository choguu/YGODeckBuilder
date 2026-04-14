package com.example.ygodeckbuilder.cardinfo.usecases

interface AddUserCardUseCase {

    suspend operator fun invoke(cardId: Long)
}