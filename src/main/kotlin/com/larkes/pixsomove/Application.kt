package com.larkes.pixsomove

import com.larkes.pixsomove.plugin.*
import io.ktor.server.application.*
import io.ktor.server.netty.*

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    setupConfig()
    configureLogging()
    configureSerialization()
    configureHTTP()
    configureRouting()
}
