package com.example

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.http.content.staticResources
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.pebble.*
import kotlinx.serialization.json.Json

fun Application.configureRouting() {
    routing {

        staticResources("/static","static")

        val idsJson = environment.classLoader // Load 1-2-3_ids.json
            .getResourceAsStream("static/1-2-3_ids.json")
            ?.bufferedReader()
            ?.use { it.readText() }
            ?: error("Missing resource: static/1-2-3_ids.json")

        val puzzleIds: Map<String, String> = Json.decodeFromString(idsJson)
        val puzzleLimit = puzzleIds.size


        get("/") {
            call.respondTemplate("main.peb",
                mapOf("max" to puzzleLimit, "default" to 1))
        }
        get("/view") {
            val puzzleIndex = call.request.queryParameters["puzzle"]
            val puzzleId = puzzleIndex?.let { puzzleIds[it] }

            if (puzzleIndex == null || puzzleId == null) {
                call.respond(HttpStatusCode.BadRequest, "Invalid puzzle index")
                return@get
            }

            call.respondTemplate("puzzle_viewer.peb",
                mapOf("puzzle" to puzzleIndex.toInt(), "ID" to puzzleId, "max" to puzzleLimit, "default" to puzzleIndex.toInt()) as Map<String, Any>
            )
        }
    }
}