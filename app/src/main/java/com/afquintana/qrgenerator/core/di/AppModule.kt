package com.afquintana.qrgenerator.core.di

import com.afquintana.qrgenerator.data.qr.ZxingQrCodeRepository
import com.afquintana.qrgenerator.domain.repository.QrCodeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    @Binds
    @Singleton
    abstract fun bindQrCodeRepository(repository: ZxingQrCodeRepository): QrCodeRepository
}
