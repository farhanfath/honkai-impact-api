package com.training

import com.training.data.repository.ValkyrieRepository
import com.training.data.service.ValkyrieService
import com.training.main.configureHTTP
import com.training.main.configureMonitoring
import com.training.main.configureRouting
import com.training.main.configureSerialization
import io.ktor.server.application.*
import io.ktor.server.netty.EngineMain

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    configureSerialization()
    configureMonitoring()
    configureHTTP()

    val valkyrieRepository = ValkyrieRepository()
    val service = ValkyrieService(valkyrieRepository)

    configureRouting(service)
}
