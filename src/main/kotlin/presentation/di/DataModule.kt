package com.training.presentation.di

import com.training.data.repository.valkyrie.ValkyrieRepository
import com.training.data.repository.valkyrie.ValkyrieRepositoryImpl
import org.koin.dsl.module

val dataModule = module {
    single<ValkyrieRepository> {
        ValkyrieRepositoryImpl()
    }
}