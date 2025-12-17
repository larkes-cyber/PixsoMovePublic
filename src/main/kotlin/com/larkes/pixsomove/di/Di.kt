package com.larkes.pixsomove.di

import com.larkes.pixsomove.feature.admin.service.AdminService
import com.larkes.pixsomove.feature.ide.service.IdeService
import com.larkes.pixsomove.feature.llm.LlmClient
import com.larkes.pixsomove.feature.llm.SystemPromptProvider
import com.larkes.pixsomove.feature.llm.auth.GigaChatAuthService
import com.larkes.pixsomove.feature.llm.auth.LlmTokenProvider
import com.larkes.pixsomove.feature.pixso.service.PixsoService
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import java.security.cert.X509Certificate
import javax.net.ssl.X509TrustManager

private val ktorClient = HttpClient(CIO) {
    engine {
        https {
            trustManager = object : X509TrustManager {
                override fun checkClientTrusted(chain: Array<out X509Certificate>?, authType: String?) {}
                override fun checkServerTrusted(chain: Array<out X509Certificate>?, authType: String?) {}
                override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
            }
        }
    }

    install(ContentNegotiation) {
        json(Json {
            prettyPrint = false
            isLenient = true
            ignoreUnknownKeys = true
        })
    }

    install(HttpTimeout) {
        requestTimeoutMillis = 180000
        connectTimeoutMillis = 10000
        socketTimeoutMillis = 30000
    }

    install(Logging) {
        logger = Logger.DEFAULT
        level = LogLevel.BODY
    }
}
private val systemPromptProvider = SystemPromptProvider()
private val llmClient = LlmClient(
    httpClient = ktorClient,
    tokenProvider = LlmTokenProvider(GigaChatAuthService(ktorClient)),
    systemPromptProvider = systemPromptProvider
)
val pixsoService = PixsoService()
val ideService = IdeService(llmClient)
val adminService = AdminService(systemPromptProvider)