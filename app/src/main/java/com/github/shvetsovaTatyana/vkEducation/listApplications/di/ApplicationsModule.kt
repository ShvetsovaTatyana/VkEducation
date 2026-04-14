package com.github.shvetsovaTatyana.vkEducation.listApplications.di

import com.github.shvetsovaTatyana.vkEducation.listApplications.data.ApplicationsApi
import com.github.shvetsovaTatyana.vkEducation.listApplications.data.ApplicationsMapper
import com.github.shvetsovaTatyana.vkEducation.listApplications.data.ApplicationsRepositoryImpl
import com.github.shvetsovaTatyana.vkEducation.listApplications.domain.ApplicationsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
interface ApplicationsModule {
    @Binds
    fun bindApplicationsRepository(impl: ApplicationsRepositoryImpl): ApplicationsRepository

    companion object {
        @Provides
        fun provideApplicationsMapper(): ApplicationsMapper {
            return ApplicationsMapper()
        }

        @Provides
        fun provideApplicationsApi(retrofit: Retrofit): ApplicationsApi {
            return retrofit.create(ApplicationsApi::class.java)
        }
    }
}