package com.training.presentation.di

import com.training.data.repository.BattleSuitRepository
import com.training.data.repository.BattleSuitRepositoryImpl
import com.training.data.repository.ValkyrieRepository
import com.training.data.repository.ValkyrieRepositoryImpl
import org.koin.dsl.module

val dataModule = module {
    single<ValkyrieRepository> {
        ValkyrieRepositoryImpl()
    }

    single<BattleSuitRepository> {
        BattleSuitRepositoryImpl()
    }
}