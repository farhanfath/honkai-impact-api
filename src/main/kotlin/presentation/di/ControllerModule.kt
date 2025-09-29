package com.training.presentation.di

import com.training.presentation.controller.BattleSuitController
import com.training.presentation.controller.ValkyrieController
import org.koin.dsl.module

val controllerModule = module {
    single {
        ValkyrieController(get())
    }

    single {
        BattleSuitController(get())
    }
}