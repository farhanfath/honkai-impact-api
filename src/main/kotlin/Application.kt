package com.training

import com.training.main.configureHTTP
import com.training.main.configureMonitoring
import com.training.main.configureRouting
import com.training.main.configureSerialization
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureSerialization()
    configureMonitoring()
    configureHTTP()
    configureRouting()
}
