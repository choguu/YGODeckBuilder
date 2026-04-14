package com.example.ygodeckbuilder.deckinfo.usecases

interface DeleteUserDeckUseCase {

    suspend operator fun invoke(deckId: Long): Boolean
}