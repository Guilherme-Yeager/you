package io.github.guilhermeyeager.you.data.local.momento

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "momento")
data class LocalMomento(

    @PrimaryKey(autoGenerate = true)
    val id: Long?,
    val descricao: String,
    val timestamp: Long,
    val latitude: Double,
    val longitude: Double,
    val sincronizado: Boolean = false
)