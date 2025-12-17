package com.larkes.pixsomove.feature.admin.service

import com.larkes.pixsomove.config.AppConfig
import com.larkes.pixsomove.feature.admin.model.UpdateConfigRequest
import com.larkes.pixsomove.feature.llm.PromptHistoryItem
import com.larkes.pixsomove.feature.llm.SystemPromptProvider

class AdminService(
    private val systemPromptProvider: SystemPromptProvider
) {

    fun getSystemPrompt(): String {
        return systemPromptProvider.getSystemPrompt()
    }

    fun updateSystemPrompt(newPrompt: String) {
        systemPromptProvider.updateSystemPrompt(newPrompt)
    }

    fun getPromptHistory(): List<PromptHistoryItem> {
        return systemPromptProvider.getHistory()
    }

    fun getCurrentConfig(): Map<String, Any> {
        return mapOf(
            "llmName" to AppConfig.llmName,
            "llmBaseUrl" to AppConfig.llmBaseUrl,
            "gigaChatEnabled" to AppConfig.gigaChatEnabled
        )
    }

    fun updateConfig(request: UpdateConfigRequest) {
        AppConfig.llmName = request.llmName
        AppConfig.llmBaseUrl = request.llmBaseUrl
        if (!request.clientSecret.isNullOrBlank()) {
            AppConfig.clientSecret = request.clientSecret
        }
        AppConfig.gigaChatEnabled = request.gigaChatEnabled
    }
}
