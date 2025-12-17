package com.larkes.pixsomove.feature.llm

import kotlinx.serialization.Serializable
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Serializable
data class PromptHistoryItem(
    val prompt: String,
    val timestamp: String
)

class SystemPromptProvider {
    private var systemPrompt: String =
        """Generate compose code from following json structure of pixso design page. 
            |Send ONLY raw code without additional formatting, symbols, markdown. 
            |If there is dsComponentDescription field in json structure use it's value for calling design system component instead of default compose code.
            |Use `package` for import.
            |If you see ru.sber.nova.composecore.utils.segment.Text call it like "Some text".toText()
        """".trimMargin()
    private val promptHistory = mutableListOf<PromptHistoryItem>()
    private val maxHistorySize = 5

    fun getSystemPrompt(): String {
        return systemPrompt
    }

    fun updateSystemPrompt(newPrompt: String) {
        // Check if new prompt already exists in history and remove it
        promptHistory.removeIf { it.prompt == newPrompt }

        // Add current prompt to history before updating
        if (systemPrompt.isNotBlank() && systemPrompt != newPrompt) {
            val timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            promptHistory.add(0, PromptHistoryItem(systemPrompt, timestamp))

            // Keep only last 5 items
            if (promptHistory.size > maxHistorySize) {
                promptHistory.removeAt(promptHistory.size - 1)
            }
        }

        systemPrompt = newPrompt
    }

    fun getHistory(): List<PromptHistoryItem> {
        return promptHistory.toList()
    }
}