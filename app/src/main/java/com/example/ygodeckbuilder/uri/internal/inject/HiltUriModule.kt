package com.example.ygodeckbuilder.uri.internal.inject

import com.example.ygodeckbuilder.uri.DeleteUriUseCase
import com.example.ygodeckbuilder.uri.UriFactory
import com.example.ygodeckbuilder.uri.internal.DeleteUriUseCaseImpl
import com.example.ygodeckbuilder.uri.internal.UriFactoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltUriModule {

    @Binds
    abstract fun bindUriFactory(
        impl: UriFactoryImpl,
    ): UriFactory

    @Binds
    abstract fun bindDeleteUriUseCase(
        deleteUriUseCaseImpl: DeleteUriUseCaseImpl,
    ): DeleteUriUseCase
}
