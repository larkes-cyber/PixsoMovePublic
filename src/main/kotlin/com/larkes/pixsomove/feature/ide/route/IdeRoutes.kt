package com.larkes.pixsomove.feature.ide.route

import com.larkes.pixsomove.di.ideService
import com.larkes.pixsomove.feature.ide.model.request.GenerateCodeRequest
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.ideRouting() {
    route("/grid"){
        get("/{projectId}") {
            val projectId = call.parameters["projectId"] ?: return@get
            call.respond(ideService.getPixsoGrid(projectId))
        }
        get("/{projectId}/item/{nodeId}") {
            val projectId = call.parameters["projectId"] ?: return@get
            val nodeId = call.parameters["nodeId"] ?: return@get
            call.respond(ideService.getGridItemChilds(projectId=projectId, nodeId = nodeId))
        }
    }

    route("/pages") {

        get {
            call.respond(ideService.getPixsoPages())
        }

        get("/{id}") {
            val pageId = call.parameters["id"]
            if (pageId == null) {
                call.respond(message = "No id provided", status = HttpStatusCode.NotFound)
                return@get
            }

            val response = ideService.getPageTree(pageId)
            if (response != null) {
                call.respond(response)
            } else {
                call.respond(message = "No data found for $pageId", status = HttpStatusCode.NotFound)
            }
        }

        post("/{id}/generate") {
            val pageId = call.parameters["id"]
            if (pageId == null) {
                call.respond(message = "No id provided", status = HttpStatusCode.NotFound)
                return@post
            }

            val request = call.receive<GenerateCodeRequest>()
            val response = ideService.generateCode(
                pageId = pageId,
                nodeId = request.nodeId,
                prompt = request.prompt
            )

            if (response != null) {
                call.respond(response)
            } else {
                call.respond(message = "Code generation error", status = HttpStatusCode.InternalServerError)
            }
        }
    }
}