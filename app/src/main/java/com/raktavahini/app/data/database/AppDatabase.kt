package com.raktavahini.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.raktavahini.app.data.model.DonationLog
import com.raktavahini.app.data.model.Donor

@Database(
    entities = [Donor::class, DonationLog::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun donorDao(): DonorDao
    abstract fun donationLogDao(): DonationLogDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "rakta_vahini_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
