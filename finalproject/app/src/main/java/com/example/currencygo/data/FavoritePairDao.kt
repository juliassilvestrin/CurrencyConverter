package com.example.currencygo.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

//his is for favorite pairs
//all the functions to interact with the database
@Dao
interface FavoritePairDao {

    //get all favorite pairs from the database
    //returns a flow so the ui  can updats auto when data changes
    @Query("SELECT * FROM favorite_pairs")
    fun getAllFavorites(): Flow<List<FavoritePair>>

    //add a new favorite pair
    @Insert
    suspend fun insertFavorite(favoritePair: FavoritePair)

    //delete a favorite pair
    @Delete
    suspend fun deleteFavorite(favoritePair: FavoritePair)

    //check if a pair already exists ( so i dont get duplicates)
    @Query("SELECT * FROM favorite_pairs WHERE fromCurrency = :from AND toCurrency = :to")
    suspend fun getFavorite(from: String, to: String): FavoritePair?
}