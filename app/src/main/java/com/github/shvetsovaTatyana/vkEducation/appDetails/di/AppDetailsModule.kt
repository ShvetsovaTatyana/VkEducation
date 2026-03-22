package com.github.shvetsovaTatyana.vkEducation.appDetails.di

import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsApi
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsMapper
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsRepositoryImpl
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface AppDetailsModule {
    @Binds
    fun bindAppsRepository(impl: AppDetailsRepositoryImpl): AppRepository

    companion object {
        @Provides
        fun provideMapper(): AppDetailsMapper {
            return AppDetailsMapper()
        }

        @Provides
        fun provideApi(): AppDetailsApi {
            return AppDetailsApi()
        }
    }
}
