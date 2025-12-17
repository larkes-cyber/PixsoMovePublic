package com.larkes.pixsomove.plugin

import com.larkes.pixsomove.feature.admin.route.adminRouting
import com.larkes.pixsomove.feature.ide.route.ideRouting
import com.larkes.pixsomove.feature.pixso.route.pixsoRouting
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        pixsoRouting()
        ideRouting()
        adminRouting()
    }
}