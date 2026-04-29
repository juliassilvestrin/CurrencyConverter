package com.example.currencygo.data

import androidx.room.Entity
import androidx.room.PrimaryKey
//room entity
//storing favorite currency pairs in the database
//each row is one favorite pair like usd to eur

@Entity(tableName = "favorite_pairs")
data class FavoritePair(
    //id is auto generate
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    //the currency im converting from
    val fromCurrency: String,
    //the currency im converting to
    val toCurrency: String
)