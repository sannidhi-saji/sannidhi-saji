package com.nammapride.server

import com.nammapride.server.plugins.configureRouting
import com.nammapride.server.plugins.configureSerialization
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.cors.routing.*

fun main() {
    val port = System.getenv("PORT")?.toIntOrNull() ?: 8080
    embeddedServer(Netty, port = port, host = "0.0.0.0") {
        install(CORS) { anyHost() }
        configureSerialization()
        configureRouting()
    }.start(wait = true)
}
