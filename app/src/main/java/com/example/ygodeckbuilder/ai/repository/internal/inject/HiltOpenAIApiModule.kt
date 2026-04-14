package com.example.ygodeckbuilder.ai.repository.internal.inject

import com.example.ygodeckbuilder.ai.repository.OpenAIApiRepository
import com.example.ygodeckbuilder.ai.repository.internal.OpenAIApiRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltOpenAIApiModule {

    @Binds
    abstract fun bindOpenAIApiRepositoryImpl(
        openAIApiRepositoryImpl: OpenAIApiRepositoryImpl,
    ): OpenAIApiRepository
}
