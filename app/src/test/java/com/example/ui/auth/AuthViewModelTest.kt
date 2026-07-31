package com.example.ui.auth

import com.example.data.auth.AuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private val mockRepository = object : AuthRepository {
        override suspend fun signIn(email: String, pass: String): Result<Unit> {
            return if (email == "test@example.com" && pass == "password") {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Invalid credentials"))
            }
        }

        override suspend fun signUp(email: String, pass: String): Result<Unit> {
            return Result.success(Unit)
        }

        override suspend fun resetPassword(email: String): Result<Unit> {
            return Result.success(Unit)
        }

        override suspend fun signOut(): Result<Unit> {
            return Result.success(Unit)
        }

        override suspend fun restoreSession(): Result<Boolean> {
            return Result.success(false)
        }

        override suspend fun completeOnboarding(): Result<Unit> {
            return Result.success(Unit)
        }

        override fun getCurrentUserId(): String? {
            return "test_user_id"
        }
    }

    private lateinit var classUnderTest: AuthViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        classUnderTest = AuthViewModel(mockRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `signIn with valid credentials updates state correctly`() = runTest {
        classUnderTest.signIn("test@example.com", "password") {}
        
        testDispatcher.scheduler.advanceUntilIdle()
        
        val state = classUnderTest.authState.value
        assertFalse(state.isLoading)
        assertTrue(state.isAuthenticated)
        assertEquals(null, state.error)
    }

    @Test
    fun `signIn with invalid credentials updates error state`() = runTest {
        classUnderTest.signIn("wrong@example.com", "wrongpass") {}
        
        testDispatcher.scheduler.advanceUntilIdle()
        
        val state = classUnderTest.authState.value
        assertFalse(state.isLoading)
        assertFalse(state.isAuthenticated)
        assertEquals("Invalid credentials", state.error)
    }
}
