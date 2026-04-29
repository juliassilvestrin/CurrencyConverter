package com.example.currencygo.data

import kotlinx.serialization.Serializable

//this is the data class that holds info about each currency
//converting json to kotlin
@Serializable
data class Currency(
    //currency code
    val code: String,
    //the full name
    val name: String,
    //the exchange rate but compared to the base currency
    val rate: Double,
    //the country code for the flag image (other api)
    val countryCode: String
)

//api returns:
//it has the base currency and a map of all the rates
@Serializable
data class ExchangeRateResponse(
    val base: String,
    val date: String,
    val rates: Map<String, Double>
)