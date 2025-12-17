package com.larkes.pixsomove.feature.admin.route

import com.larkes.pixsomove.di.adminService
import com.larkes.pixsomove.feature.admin.model.UpdateConfigRequest
import com.larkes.pixsomove.feature.admin.model.UpdatePromptRequest
import com.larkes.pixsomove.feature.admin.template.configEditorTemplate
import com.larkes.pixsomove.feature.admin.template.promptEditorTemplate
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.adminRouting() {
    route("/admin") {

        get("/prompt") {
            val currentPrompt = adminService.getSystemPrompt()
            call.respondText(
                contentType = ContentType.Text.Html,
                text = promptEditorTemplate(currentPrompt)
            )
        }

        post("/prompt") {
            try {
                val request = call.receive<UpdatePromptRequest>()

                if (request.prompt.isBlank()) {
                    call.respond(
                        status = HttpStatusCode.BadRequest,
                        message = "Prompt cannot be empty"
                    )
                    return@post
                }

                adminService.updateSystemPrompt(request.prompt)
                call.respond(HttpStatusCode.OK, mapOf("message" to "Prompt updated successfully"))
            } catch (e: Exception) {
                call.respond(
                    status = HttpStatusCode.InternalServerError,
                    message = "Failed to update prompt: ${e.message}"
                )
            }
        }

        get("/prompt/history") {
            try {
                val history = adminService.getPromptHistory()
                call.respond(history)
            } catch (e: Exception) {
                call.respond(
                    status = HttpStatusCode.InternalServerError,
                    message = "Failed to fetch history: ${e.message}"
                )
            }
        }

        get("/config") {
            val currentConfig = adminService.getCurrentConfig()
            call.respondText(
                contentType = ContentType.Text.Html,
                text = configEditorTemplate(currentConfig)
            )
        }

        post("/config") {
            try {
                val request = call.receive<UpdateConfigRequest>()

                if (request.llmName.isBlank() || request.llmBaseUrl.isBlank()) {
                    call.respond(
                        status = HttpStatusCode.BadRequest,
                        message = "LLM Name and Base URL cannot be empty"
                    )
                    return@post
                }

                adminService.updateConfig(request)
                call.respond(HttpStatusCode.OK, mapOf("message" to "Config updated successfully"))
            } catch (e: Exception) {
                call.respond(
                    status = HttpStatusCode.InternalServerError,
                    message = "Failed to update config: ${e.message}"
                )
            }
        }
    }
}
