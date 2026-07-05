package io.github.guilhermeyeager.you.data.local.momento

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [LocalMomento::class], version = 1, exportSchema = false)
abstract class MomentoDatabase : RoomDatabase() {

    abstract fun momentoDao(): MomentoDao
}