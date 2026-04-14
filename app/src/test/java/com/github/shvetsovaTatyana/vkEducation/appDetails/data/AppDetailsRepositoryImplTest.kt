package com.github.shvetsovaTatyana.vkEducation.appDetails.data

import com.github.shvetsovaTatyana.vkEducation.appDetails.data.local.AppDetailsDao
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.local.AppDetailsEntity
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyNoInteractions
import org.mockito.kotlin.whenever

class AppDetailsRepositoryImplTest {
    private val mapper: AppDetailsMapper = mock()
    private val api: AppDetailsApi = mock()
    private val dao: AppDetailsDao = mock()

    private val repository = AppDetailsRepositoryImpl(mapper, api, dao)

    @Test
    fun `getAppDetails EXPECT fetch from network when local is empty`() = runTest {
        val id = "1"
        val databaseFlow = MutableStateFlow<AppDetailsEntity?>(null)
        val mockDto = mock<AppDetailsDto>()
        val mockEntity = mock<AppDetailsEntity>()
        val mockDomain =
            mock<com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetails>()

        whenever(dao.getAppDetailsById(id)).thenReturn(databaseFlow)
        whenever(api.getAppDetails(id)).thenReturn(mockDto)
        whenever(mapper.toEntity(mockDto)).thenReturn(mockEntity)
        whenever(mapper.toDomain(mockEntity)).thenReturn(mockDomain)

        whenever(dao.insertAppDetails(mockEntity)).thenAnswer {
            databaseFlow.value = mockEntity
        }

        val result = repository.getAppDetails(id).first()

        verify(api).getAppDetails(id)
        verify(dao).insertAppDetails(mockEntity)
        assertThat(result).isEqualTo(mockDomain)
    }

    @Test
    fun `getAppDetails EXPECT return from local and NO network call when data exists`() = runTest {
        val id = "2"
        val mockEntity = mock<AppDetailsEntity>()
        val mockDomain =
            mock<com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetails>()

        whenever(dao.getAppDetailsById(id)).thenReturn(flowOf(mockEntity))
        whenever(mapper.toDomain(mockEntity)).thenReturn(mockDomain)

        val result = repository.getAppDetails(id).first()

        verifyNoInteractions(api)

        assertThat(result).isEqualTo(mockDomain)
    }

    @Test
    fun `getAppDetails EXPECT throw exception when network fails and local is empty`() = runTest {
        val id = "app_error"
        whenever(dao.getAppDetailsById(id)).thenReturn(flowOf(null))
        whenever(api.getAppDetails(id)).thenThrow(RuntimeException("Network Error"))

        assertThrows<RuntimeException> {
            repository.getAppDetails(id).first()
        }

        verify(dao, never()).insertAppDetails(any())
    }
}