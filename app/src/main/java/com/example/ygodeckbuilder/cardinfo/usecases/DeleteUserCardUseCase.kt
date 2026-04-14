package com.example.ygodeckbuilder.cardinfo.usecases

interface DeleteUserCardUseCase {

    suspend operator fun invoke(cardId: Long)
}