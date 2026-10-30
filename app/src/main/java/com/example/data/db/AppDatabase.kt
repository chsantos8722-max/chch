package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.data.db.converter.RoomConverters
import com.example.data.db.dao.CadernoDeErrosDao
import com.example.data.db.dao.CategoryDao
import com.example.data.db.dao.DisciplineDao
import com.example.data.db.dao.PhaseDao
import com.example.data.db.dao.ProgressRecordDao
import com.example.data.db.dao.QuestionDao
import com.example.data.db.dao.UserMistakeDao
import com.example.data.db.entity.CadernoDeErros
import com.example.data.db.entity.CategoryEntity
import com.example.data.db.entity.DisciplineEntity
import com.example.data.db.entity.Erro
import com.example.data.db.entity.PhaseEntity
import com.example.data.db.entity.ProgressoFase
import com.example.data.db.entity.Questao

@Database(
    entities = [
        CategoryEntity::class,
        DisciplineEntity::class,
        PhaseEntity::class,
        Questao::class,
        ProgressoFase::class,
        Erro::class,
        CadernoDeErros::class
    ],
    version = 5,
    exportSchema = false
)
@TypeConverters(RoomConverters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun categoryDao(): CategoryDao
    abstract fun disciplineDao(): DisciplineDao
    abstract fun phaseDao(): PhaseDao
    abstract fun questionDao(): QuestionDao
    abstract fun progressRecordDao(): ProgressRecordDao
    abstract fun userMistakeDao(): UserMistakeDao
    abstract fun cadernoDeErrosDao(): CadernoDeErrosDao

    companion object {
        const val DATABASE_NAME = "fase_policial_db"

        fun buildDatabase(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                DATABASE_NAME
            )
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()
        }
    }
}
