package com.example.tymkov.gametracker.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL

val MIGRATION_1_2 = object : Migration(1, 2) {

    override suspend fun migrate(
        connection: SQLiteConnection
    ) {
        connection.execSQL(
            "ALTER TABLE games ADD COLUMN thumbnailUrl TEXT"
        )
    }
}

@Database(
    entities = [GameEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun gameDao(): GameDao
}