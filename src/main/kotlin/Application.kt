package com.training

import com.training.presentation.di.appModule
import com.training.presentation.main.configureHTTP
import com.training.presentation.main.configureMonitoring
import com.training.presentation.main.configureRouting
import com.training.presentation.main.configureSerialization
import io.ktor.server.application.*
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.*
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun main() {
    embeddedServer(Netty, port = 9090, host = "0.0.0.0") {
        module()
    }.start(wait = true)
}

fun Application.module() {
    install(Koin) {
        slf4jLogger()
        modules(appModule)
    }

    configureSerialization()
    configureMonitoring()
    configureHTTP()
    configureRouting()
}
