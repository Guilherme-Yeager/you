package io.github.guilhermeyeager.you.data.network.momento

import kotlinx.serialization.Serializable

@Serializable
data class NetworkMomento(
    val id: Long? = null,
    val descricao: String,
    val timestamp: Long,
    val latitude: Double,
    val longitude: Double
)