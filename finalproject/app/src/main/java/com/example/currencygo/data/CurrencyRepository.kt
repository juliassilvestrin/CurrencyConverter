package com.example.currencygo.data

import kotlinx.coroutines.flow.Flow


//this file talks to both the api and the database
//view model only taks to this!!!
//functions


//for internet and database calls
class CurrencyRepository(
    private val apiService: CurrencyApiService,
    private val favoritePairDao: FavoritePairDao
) {

    //get exchange rates from the api
    suspend fun getLatestRates(base: String = "USD"): ExchangeRateResponse {
        return apiService.getLatestRates(base)
    }

    //get all favorites from database
    //flow (ui updates auto)
    fun getAllFavorites(): Flow<List<FavoritePair>> {
        return favoritePairDao.getAllFavorites()
    }

    //add a favorite pair to database
    suspend fun addFavorite(from: String, to: String) {
        // check for cuplicates here
        val existing = favoritePairDao.getFavorite(from, to)
        if (existing == null) {
            favoritePairDao.insertFavorite(FavoritePair(fromCurrency = from, toCurrency = to))
        }
    }

    //delete a favorite pair from database
    suspend fun deleteFavorite(favoritePair: FavoritePair) {
        favoritePairDao.deleteFavorite(favoritePair)
    }
}