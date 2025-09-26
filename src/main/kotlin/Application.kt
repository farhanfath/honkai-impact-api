package com.training

import com.training.presentation.main.configureHTTP
import com.training.presentation.main.configureMonitoring
import com.training.presentation.main.configureRouting
import com.training.presentation.main.configureSerialization
import io.ktor.server.application.*
import io.ktor.server.netty.EngineMain

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    configureSerialization()
    configureMonitoring()
    configureHTTP()

    configureRouting()
}
