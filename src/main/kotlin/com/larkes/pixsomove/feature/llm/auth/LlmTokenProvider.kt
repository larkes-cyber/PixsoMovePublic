package com.larkes.pixsomove.feature.llm.auth

import com.larkes.pixsomove.config.AppConfig
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class LlmTokenProvider(
    private val authService: GigaChatAuthService
) {
    private var cachedToken: String? = null
    private var tokenExpiresAt: Long = 0
    private val mutex = Mutex()

    suspend fun provideToken(): String {
        if (!AppConfig.gigaChatEnabled) return AppConfig.clientSecret

        return mutex.withLock {
            val currentTime = System.currentTimeMillis() / 1000

            if (cachedToken == null || currentTime >= tokenExpiresAt - 60) {
                val authResponse = authService.authenticate()
                cachedToken = authResponse.accessToken
                tokenExpiresAt = authResponse.expiresAt / 1000
            }

            cachedToken.orEmpty()
        }
    }
}