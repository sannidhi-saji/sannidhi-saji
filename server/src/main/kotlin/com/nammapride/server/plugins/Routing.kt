package com.nammapride.server.plugins

import com.nammapride.server.data.AuthRequest
import com.nammapride.server.data.AuthResponse
import com.nammapride.server.data.DummyData
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

private val users = ConcurrentHashMap<String, Pair<String, String>>() // email -> (password, name)
private val tokens = ConcurrentHashMap<String, String>() // token -> email

fun Application.configureRouting() {
    routing {
        post("/auth/register") {
            val req = call.receive<AuthRequest>()
            if (req.email.isBlank() || req.password.isBlank()) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Email and password required"))
                return@post
            }
            if (users.containsKey(req.email)) {
                call.respond(HttpStatusCode.Conflict, mapOf("error" to "Email already registered"))
                return@post
            }
            users[req.email] = Pair(req.password, req.name.ifBlank { req.email.substringBefore("@") })
            val token = UUID.randomUUID().toString()
            tokens[token] = req.email
            call.respond(AuthResponse(token = token, name = users[req.email]!!.second))
        }

        post("/auth/login") {
            val req = call.receive<AuthRequest>()
            val stored = users[req.email]
            if (stored == null || stored.first != req.password) {
                call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Invalid credentials"))
                return@post
            }
            val token = UUID.randomUUID().toString()
            tokens[token] = req.email
            call.respond(AuthResponse(token = token, name = stored.second))
        }

        route("/api") {
            get("/events") {
                val day = call.request.queryParameters["day"]?.toIntOrNull() ?: 0
                val dayIndex = day.coerceIn(0, DummyData.events.size - 1)
                call.respond(DummyData.events[dayIndex])
            }

            get("/alerts") {
                call.respond(DummyData.alerts)
            }

            get("/lostfound") {
                call.respond(DummyData.lostFound)
            }

            get("/cultural") {
                call.respond(DummyData.cultural)
            }

            get("/parking") {
                call.respond(DummyData.parking)
            }
        }
    }
}
