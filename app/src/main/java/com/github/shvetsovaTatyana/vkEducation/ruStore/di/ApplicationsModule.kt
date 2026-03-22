package com.github.shvetsovaTatyana.vkEducation.ruStore.di

import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsApi
import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsMapper
import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsMockRepositoryImpl
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface ApplicationsModule {
    @Binds
    fun bindAppsRepository(impl: ApplicationsMockRepositoryImpl): ApplicationsRepository

    companion object {
        @Provides
        fun provideMapper(): ApplicationsMapper {
            return ApplicationsMapper()
        }

        @Provides
        fun provideApi(): ApplicationsApi {
            return ApplicationsApi()
        }
    }
}