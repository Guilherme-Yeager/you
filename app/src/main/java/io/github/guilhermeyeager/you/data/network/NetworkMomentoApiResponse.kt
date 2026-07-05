package io.github.guilhermeyeager.you.data.network

import kotlinx.serialization.Serializable

@Serializable
data class NetworkMomentoApiResponse<T>(
    val sucesso: Boolean,
    val mensagem: String,
    val timestamp: Long,
    val data: T?
)