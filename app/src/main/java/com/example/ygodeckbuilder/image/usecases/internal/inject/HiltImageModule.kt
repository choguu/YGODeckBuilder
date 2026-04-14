package com.example.ygodeckbuilder.image.usecases.internal.inject

import com.example.ygodeckbuilder.image.usecases.DownloadImageUseCase
import com.example.ygodeckbuilder.image.usecases.GetCardNamesFromImageUseCase
import com.example.ygodeckbuilder.image.usecases.GetImageBitmapFromUriUseCase
import com.example.ygodeckbuilder.image.usecases.GetTextFromImageUseCase
import com.example.ygodeckbuilder.image.usecases.internal.DownloadImageUseCaseImpl
import com.example.ygodeckbuilder.image.usecases.internal.GetCardNamesFromImageUseCaseImpl
import com.example.ygodeckbuilder.image.usecases.internal.GetImageBitmapFromUriUseCaseImpl
import com.example.ygodeckbuilder.image.usecases.internal.GetTextFromImageUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltImageModule {

    @Binds
    abstract fun bindGetTextFromImageUseCase(
        getTextFromImageUseCaseImpl: GetTextFromImageUseCaseImpl,
    ): GetTextFromImageUseCase

    @Binds
    abstract fun bindGetImageBitmapFromUriUseCase(
        getImageBitmapFromUriUseCaseImpl: GetImageBitmapFromUriUseCaseImpl,
    ): GetImageBitmapFromUriUseCase

    @Binds
    abstract fun bindDownloadImageUseCase(
        downloadImageUseCaseImpl: DownloadImageUseCaseImpl,
    ): DownloadImageUseCase

    @Binds
    abstract fun bindGetCardNameFromImageUseCase(
        getCardNamesFromImageUseCaseImpl: GetCardNamesFromImageUseCaseImpl,
    ): GetCardNamesFromImageUseCase
}
