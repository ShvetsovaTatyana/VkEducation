package com.github.shvetsovaTatyana.vkEducation.listApplications.data

import com.github.shvetsovaTatyana.vkEducation.listApplications.domain.Application
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyNoInteractions
import org.mockito.kotlin.whenever

class ApplicationsRepositoryImplTest {
    private val mapper: ApplicationsMapper = mock()
    private val applicationsApi: ApplicationsApi = mock()
    private val repository = ApplicationsRepositoryImpl(applicationsApi, mapper)

    @Test
    fun `getAllApplications EXPECT correct mapping and returns domain list`() = runTest {
        val mockDto = mock<ApplicationsDto>()
        val mockDomain = mock<Application>()
        val dtoList = listOf(mockDto)

        whenever(applicationsApi.getApplicationsDto()).thenReturn(dtoList)
        whenever(mapper.toDomain(mockDto)).thenReturn(mockDomain)
        val result = repository.getAllApplications()

        assertThat(result).hasSize(1)
        assertThat(result[0]).isEqualTo(mockDomain)

        verify(mapper).toDomain(mockDto)
    }

    @Test
    fun `getAllApplications EXPECT empty list when API returns empty`() = runTest {
        whenever(applicationsApi.getApplicationsDto()).thenReturn(emptyList())
        val result = repository.getAllApplications()
        assertThat(result).isEmpty()
        verifyNoInteractions(mapper)
    }

    @Test
    fun `getAllApplications EXPECT exception when API fails`() = runTest {
        whenever(applicationsApi.getApplicationsDto()).thenThrow(RuntimeException("Network Error"))

        org.junit.jupiter.api.assertThrows<RuntimeException> {
            repository.getAllApplications()
        }
        verifyNoInteractions(mapper)
    }
}