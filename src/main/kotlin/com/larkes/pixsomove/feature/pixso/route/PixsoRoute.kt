package com.larkes.pixsomove.feature.pixso.route

import com.example.models.PixsoNodeRequest
import com.larkes.pixsomove.db.DesignDatabase
import com.larkes.pixsomove.feature.pixso.model.DesignDbEntity
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import java.time.LocalDateTime
import java.util.UUID

fun Route.pixsoRouting() {
    post("/sendPixsoNodes") {
        try {
            println("=== PIXSO REQUEST RECEIVED ===")
            println("Timestamp: ${LocalDateTime.now()}")

            // Получаем запрос
            val request = call.receive<PixsoNodeRequest>()

            // Логируем информацию о запросе
            println("Project: ${request.projectName ?: "Unknown"}")
            println("Page: ${request.pageName ?: "Unknown"} (ID: ${request.pageId ?: "N/A"})")
            println("Timestamp in request: ${request.timestamp}")
            println("Total nodes: ${request.nodes.size}")

            // Подсчитываем общее количество узлов (включая вложенные)
            val designId = UUID.randomUUID().toString()

            // Пример логирования структуры
            if (request.nodes.isNotEmpty()) {
                val firstNode = request.nodes.first()

                DesignDatabase.database[designId] = DesignDbEntity(
                    id = designId,
                    name = request.pageName.orEmpty(),
                    fullNodes = request.nodes,
                    shortNodes = request.visualGraph ?: listOf(),
                    projectName = request.projectName.orEmpty()
                )

                println("First node type: ${firstNode.type}")
                println("First node name: ${firstNode.name}")
                println("First node children: ${firstNode.children?.size ?: 0}")
            }

            // Сохраняем данные в файл для отладки (опционально)



            // Отправляем успешный ответ
            call.respond(designId)

        } catch (e: Exception) {
            println("=== PIXSO ERROR ===")
            println("Error: ${e.message}")
            e.printStackTrace()

            call.respond(
                HttpStatusCode.BadRequest,
                mapOf(
                    "status" to "error",
                    "message" to "Failed to process Pixso data: ${e.message}",
                    "timestamp" to LocalDateTime.now().toString()
                )
            )
        }
    }
}