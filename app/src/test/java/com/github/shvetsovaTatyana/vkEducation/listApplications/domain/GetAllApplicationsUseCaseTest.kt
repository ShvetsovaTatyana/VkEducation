package com.github.shvetsovaTatyana.vkEducation.listApplications.domain

import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class GetAllApplicationsUseCaseTest {
    @Test
    fun `invoke EXPECT repository returns list of applications`() = runTest {
        val repository: ApplicationsRepository = mock()
        val useCase = GetAllApplicationsUseCase(repository)

        val mockList = listOf(
            Application(id = "1", name = "App 1", icon = "", description = "", category = ""),
            Application(id = "2", name = "App 2", icon = "", description = "", category = "")
        )
        whenever(repository.getAllApplications()).thenReturn(mockList)

        val result = useCase()

        assertThat(result).hasSize(2)
        assertThat(result).isEqualTo(mockList)
    }

    @Test
    fun `invoke EXPECT empty list when repository has no applications`() = runTest {
        val repository: ApplicationsRepository = mock()
        val useCase = GetAllApplicationsUseCase(repository)

        whenever(repository.getAllApplications()).thenReturn(emptyList())

        val result = useCase()

        assertThat(result).isEmpty()
    }

    @Test
    fun `invoke EXPECT exception when repository fails`() = runTest {
        val repository: ApplicationsRepository = mock()
        val useCase = GetAllApplicationsUseCase(repository)

        whenever(repository.getAllApplications()).thenThrow(RuntimeException("Network Error"))

        assertThrows<RuntimeException> {
            useCase()
        }
    }
}