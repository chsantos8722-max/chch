package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.data.db.converter.RoomConverters
import com.example.data.db.dao.CadernoDeErrosDao
import com.example.data.db.entity.CadernoDeErros

/**
 * Classe de banco de dados (RoomDatabase) para gerenciar as entidades do 'Caderno de Erros'.
 * Fornece acesso ao [CadernoDeErrosDao] com configuração Singleton e builders para testes e produção.
 */
@Database(
    entities = [
        CadernoDeErros::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(RoomConverters::class)
abstract class CadernoDeErrosDatabase : RoomDatabase() {

    abstract fun cadernoDeErrosDao(): CadernoDeErrosDao

    companion object {
        const val DATABASE_NAME = "caderno_de_erros.db"

        @Volatile
        private var INSTANCE: CadernoDeErrosDatabase? = null

        fun getInstance(context: Context): CadernoDeErrosDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CadernoDeErrosDatabase::class.java,
                    DATABASE_NAME
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }

        fun buildInMemory(context: Context): CadernoDeErrosDatabase {
            return Room.inMemoryDatabaseBuilder(
                context.applicationContext,
                CadernoDeErrosDatabase::class.java
            )
            .allowMainThreadQueries()
            .build()
        }
    }
}

typealias CadernoErrosDatabase = CadernoDeErrosDatabase
