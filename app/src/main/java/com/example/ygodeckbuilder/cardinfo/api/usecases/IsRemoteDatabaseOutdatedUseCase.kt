package com.example.ygodeckbuilder.cardinfo.api.usecases

interface IsRemoteDatabaseOutdatedUseCase {

    suspend operator fun invoke(): Boolean
}