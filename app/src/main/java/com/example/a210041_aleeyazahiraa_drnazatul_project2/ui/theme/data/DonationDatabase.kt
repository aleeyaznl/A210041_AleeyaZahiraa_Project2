package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.data //ni untuk create database room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.model.DonationEntity

@Database(
    entities = [DonationEntity::class], //ini utk declare table
    version = 1,
    exportSchema = false
)

abstract class DonationDatabase : RoomDatabase() {

    abstract fun donationDao(): DonationDao //ini untuk access DAO

    companion object {

        @Volatile
        private var INSTANCE: DonationDatabase? = null

        fun getDatabase(
            context: Context
        ): DonationDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance =
                    Room.databaseBuilder(
                        context.applicationContext,
                        DonationDatabase::class.java,
                        "donation_database" //ini nama database room
                    ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}