package io.github.guilhermeyeager.you.data.local.momento

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface MomentoDao {

    @Upsert
    suspend fun inserir(momento: LocalMomento)

    @Query("SELECT * FROM momento WHERE sincronizado = 0")
    suspend fun buscarPendentes(): List<LocalMomento>

    @Query("DELETE FROM momento WHERE id IN (:ids)")
    suspend fun deletarPorIds(ids: List<Long>)
}