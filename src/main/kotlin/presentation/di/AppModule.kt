package com.training.presentation.di

import org.koin.dsl.module

val appModule = listOf(
    dataModule,
    controllerModule
)