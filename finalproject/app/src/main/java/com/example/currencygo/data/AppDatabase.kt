package com.example.currencygo.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
//room setup
//main database class
@Database(entities = [FavoritePair::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    //this gives me access to the dao so i can call the database functions
    abstract fun favoritePairDao(): FavoritePairDao //entit

    companion object {
        //single instance from dayabse
        //volatile means all threads can see when it changes!!!
        @Volatile
        private var INSTANCE: AppDatabase? = null

        //gets the database instance
        //if it doesnt exist yet it creates one
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "currency_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}