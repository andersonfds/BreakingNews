package io.github.andersonfds.breakingnews.domain

import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository
import io.github.andersonfds.breakingnews.domain.usecase.GetHeadlinesUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class GetHeadlinesUseCaseTest {
    private lateinit var useCase: GetHeadlinesUseCase
    private lateinit var repository: HeadlinesRepository

    @Before
    fun setup() {
        repository = mockk()
        useCase = GetHeadlinesUseCase(repository)
    }

    @Test
    fun testShouldCallGetHeadlinesFromRepositoryWithAPageSizeOf21() = runTest {
        // Arrange
        coEvery { repository.fetchHeadlines(any()) } returns emptyList()

        // Act
        useCase(1)

        // Assert
        coVerify {
            repository.fetchHeadlines(
                match { it.pageSize == 21 }
            )
        }
    }
}