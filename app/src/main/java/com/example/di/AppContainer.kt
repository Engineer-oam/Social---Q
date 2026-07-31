package com.example.di

import android.content.Context
import com.example.BuildConfig
import com.example.data.auth.AuthRepository
import com.example.data.auth.AuthRepositoryImpl
import com.example.data.auth.AuthService
import com.example.data.auth.SupabaseAuthService
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage

interface AppContainer {
    val supabaseClient: SupabaseClient
    val authService: AuthService
    val authRepository: AuthRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    override val supabaseClient: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = BuildConfig.SUPABASE_URL,
            supabaseKey = BuildConfig.SUPABASE_ANON_KEY
        ) {
            install(Auth)
            install(Postgrest)
            install(Storage)
            install(Realtime)
        }
    }

    override val authService: AuthService by lazy {
        SupabaseAuthService(supabaseClient)
    }

    override val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(authService)
    }
}
