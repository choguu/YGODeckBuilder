package com.example.ygodeckbuilder.cardinfo.api.usecases.internal

import com.example.ygodeckbuilder.cardinfo.api.usecases.IsRemoteDatabaseOutdatedUseCase
import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoRemoteRepository
import javax.inject.Inject

class IsRemoteDatabaseOutdatedUseCaseImpl @Inject constructor(
    private val cardInfoRemoteRepository: CardInfoRemoteRepository,
) : IsRemoteDatabaseOutdatedUseCase {

    override suspend fun invoke(): Boolean {
        val storedVersion = cardInfoRemoteRepository.getStoredDatabaseVersion()
        val currentVersion = cardInfoRemoteRepository.getDatabaseVersion()
        if (currentVersion != null && storedVersion != currentVersion) {
            cardInfoRemoteRepository.storeDatabaseVersion(currentVersion)
            return true
        }
        return false
    }
}
