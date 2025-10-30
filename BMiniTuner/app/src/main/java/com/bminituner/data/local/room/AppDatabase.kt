package com.bminituner.data.local.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.bminituner.data.local.room.dao.*
import com.bminituner.data.local.room.entities.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.IOException

@Database(entities = [FaultCodeEntity::class, MaintenanceEntity::class, GuideEntity::class, StepEntity::class, QuizEntity::class, ModelEntity::class, EcuEntity::class, TuningMapEntity::class, ModGuideEntity::class, UserProgressEntity::class, CarEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun faultCodeDao(): FaultCodeDao
    abstract fun maintenanceDao(): MaintenanceDao
    abstract fun guideDao(): GuideDao
    abstract fun modelDao(): ModelDao
    abstract fun ecuDao(): EcuDao
    abstract fun tuningMapDao(): TuningMapDao
    abstract fun modGuideDao(): ModGuideDao
    abstract fun userProgressDao(): UserProgressDao
    abstract fun carDao(): CarDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "bmini_database"
                ).addCallback(DatabaseCallback(context)).build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback(private val context: Context) : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateDatabase(database, context)
                }
            }
        }

        private suspend fun populateDatabase(database: AppDatabase, context: Context) {
            val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
            val faultCodeListType = Types.newParameterizedType(List::class.java, FaultCodeEntity::class.java)
            val maintenanceListType = Types.newParameterizedType(List::class.java, MaintenanceEntity::class.java)
            val modelListType = Types.newParameterizedType(List::class.java, ModelEntity::class.java)
            val ecuListType = Types.newParameterizedType(List::class.java, EcuEntity::class.java)
            val tuningMapListType = Types.newParameterizedType(List::class.java, TuningMapEntity::class.java)
            val modGuideListType = Types.newParameterizedType(List::class.java, ModGuideEntity::class.java)


            // Load and insert FaultCodes
            loadJsonFromAssets(context, "obd/codes.json")?.let { json ->
                val adapter = moshi.adapter<List<FaultCodeEntity>>(faultCodeListType)
                val items = adapter.fromJson(json) ?: emptyList()
                database.faultCodeDao().insertAll(items)
            }

            // Maintenance
            loadJsonFromAssets(context, "maintenance/intervals.json")?.let { json ->
                val adapter = moshi.adapter<List<MaintenanceEntity>>(maintenanceListType)
                val items = adapter.fromJson(json) ?: emptyList()
                database.maintenanceDao().insertAll(items)
            }

            // Models
             loadJsonFromAssets(context, "catalog/models.json")?.let { json ->
                val adapter = moshi.adapter<List<ModelEntity>>(modelListType)
                val items = adapter.fromJson(json) ?: emptyList()
                database.modelDao().insertAll(items)
            }

            // ECUs
            loadJsonFromAssets(context, "ecus/ecus.json")?.let { json ->
                val adapter = moshi.adapter<List<EcuEntity>>(ecuListType)
                val items = adapter.fromJson(json) ?: emptyList()
                database.ecuDao().insertAll(items)
            }

            // Tuning Maps
            loadJsonFromAssets(context, "tuning/maps.json")?.let { json ->
                val adapter = moshi.adapter<List<TuningMapEntity>>(tuningMapListType)
                val items = adapter.fromJson(json) ?: emptyList()
                database.tuningMapDao().insertAll(items)
            }

             // Mod Guides
            loadJsonFromAssets(context, "tuning/guides.json")?.let { json ->
                val adapter = moshi.adapter<List<ModGuideEntity>>(modGuideListType)
                val items = adapter.fromJson(json) ?: emptyList()
                database.modGuideDao().insertAll(items)
            }
        }

        private fun loadJsonFromAssets(context: Context, fileName: String): String? {
            return try {
                val inputStream = context.assets.open(fileName)
                val size = inputStream.available()
                val buffer = ByteArray(size)
                inputStream.read(buffer)
                inputStream.close()
                String(buffer, Charsets.UTF_8)
            } catch (ex: IOException) {
                ex.printStackTrace()
                null
            }
        }
    }
}