package com.glia.app.di

import com.glia.app.data.MMKVStorageService
import com.glia.app.data.StorageService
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
    abstract fun bindStorageService(
        mmkvStorageService: MMKVStorageService
    ): StorageService
}
