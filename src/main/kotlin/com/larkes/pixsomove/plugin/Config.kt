package com.larkes.pixsomove.plugin

import com.larkes.pixsomove.config.AppConfig
import io.ktor.server.application.Application
import io.ktor.server.config.tryGetString

fun Application.setupConfig() {
    AppConfig.llmName = getConfigValue("app.llm.name")
    AppConfig.llmBaseUrl = getConfigValue("app.llm.base_url")
    AppConfig.clientSecret = getConfigValue("app.llm.client_secret")

    AppConfig.gigaChatEnabled = getFlag("app.gigachat.enabled")
    AppConfig.gigaChatAuthScope = getConfigValue("app.gigachat.auth_scope")
    AppConfig.gigachatAuthBaseUrl = getConfigValue("app.gigachat.auth_url")
}

private fun Application.getFlag(key: String): Boolean {
    return environment.config.tryGetString(key)?.toBooleanStrict() ?: false
}

private fun Application.getConfigValue(key: String): String {
    return environment.config.tryGetString(key).orEmpty()
}