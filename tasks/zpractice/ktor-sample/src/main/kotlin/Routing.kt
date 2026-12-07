package com.example

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        //staticResources("/static","static")
        get("/") {
            call.respondText(text= """
            <html>
                <head>
                    <title>Ktor Practice</title>
                    <link rel = "stylesheet" href = "src/main/static/styles.css">
                </head>
                <body>
                    <p>Hello, World!</p>
                </body>
            """)
        }
        get("/{name}") {
            val name = call.parameters["name"]
            call.respondText("Hello, $name!")
        }
    }
}