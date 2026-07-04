package io.github.guilhermeyeager.you.model

data class Momento (
    val id: Long?,
    val descricao: String,
    val timestamp: Long,
    val latitude: Double,
    val longitude: Double
)
