package com.larkes.pixsomove.plugin

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.cors.routing.*

fun Application.configureHTTP() {
    install(CORS) {
        allowMethod(HttpMethod.Options)
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Put)
        allowMethod(HttpMethod.Delete)
        allowMethod(HttpMethod.Patch)
        allowMethod(HttpMethod.Head)

        allowHeader(HttpHeaders.ContentType)
        allowHeader(HttpHeaders.Authorization)
        allowHeader(HttpHeaders.Accept)
        allowHeader(HttpHeaders.AccessControlAllowOrigin)
        allowHeader(HttpHeaders.UserAgent)
        allowHeader("X-Requested-With")
        allowHeader("MyCustomHeader")

        // Для работы с cookies/авторизацией
        allowCredentials = true

        // Для работы с нестандартными content-type
        allowNonSimpleContentTypes = true

        // Максимальное время кэширования preflight запроса
        maxAgeInSeconds = 3600

        anyHost() // На время разработки
    }
}
