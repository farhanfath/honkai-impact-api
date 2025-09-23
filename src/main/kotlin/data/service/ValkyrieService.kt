package com.training.data.service

import com.training.data.model.request.CreateValkyrieRequest
import com.training.data.model.response.data.Valkyrie
import com.training.data.repository.ValkyrieRepository

class ValkyrieService(private val repository: ValkyrieRepository) {

    fun getAllValkyries(): List<Valkyrie> = repository.getAllValkyries()

    fun getValkyrieById(id: Int): Valkyrie? = repository.getValkyrieById(id)

    fun postValkyrie(request: CreateValkyrieRequest): Valkyrie = repository.createValkyrie(request)

    fun deleteValkyrie(id: Int): Boolean = repository.deleteValkyrie(id)
}