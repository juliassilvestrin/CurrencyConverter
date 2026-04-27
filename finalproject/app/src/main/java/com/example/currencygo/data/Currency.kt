package com.example.currencygo.data

import kotlinx.serialization.Serializable

// this is the data class that holds info about each currency
// serializable means it can be converted from json (from the api)
@Serializable
data class Currency(
    // the currency code like USD, EUR, GBP
    val code: String,
    // the full name like US Dollar, Euro
    val name: String,
    // the exchange rate compared to the base currency
    val rate: Double,
    // the country code for the flag image (like "us" for USA)
    val countryCode: String
)

// this is what the api actually returns
// it has the base currency and a map of all the rates
@Serializable
data class ExchangeRateResponse(
    val base: String,
    val date: String,
    val rates: Map<String, Double>
)