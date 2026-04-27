package com.example.currencygo.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

//this is the api service that fetches exchange rates from the internet
//using ktor to make http requests
class CurrencyApiService {

    //setting up the ktor client with json parsing
    //ignoreunknownkeys means if the api sends extra stuff i dont care about, ignore it
    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
            })
        }
    }

    //this function calls the api and gets the latest exchange rates
    //base is the currency I want to compare against (like USD)
    suspend fun getLatestRates(base: String = "USD"): ExchangeRateResponse {
        val url = "https://api.frankfurter.dev/v1/latest?base=$base"
        return client.get(url).body()
    }
}

//this maps currency codes to their full names
//the api doesnt give the names so i had to hardcode them aaaa
val currencyNames = mapOf(
    "USD" to "US Dollar",
    "EUR" to "Euro",
    "GBP" to "British Pound",
    "JPY" to "Japanese Yen",
    "AUD" to "Australian Dollar",
    "CAD" to "Canadian Dollar",
    "CHF" to "Swiss Franc",
    "CNY" to "Chinese Yuan",
    "SEK" to "Swedish Krona",
    "NZD" to "New Zealand Dollar",
    "MXN" to "Mexican Peso",
    "SGD" to "Singapore Dollar",
    "HKD" to "Hong Kong Dollar",
    "NOK" to "Norwegian Krone",
    "KRW" to "South Korean Won",
    "TRY" to "Turkish Lira",
    "INR" to "Indian Rupee",
    "RUB" to "Russian Ruble",
    "BRL" to "Brazilian Real",
    "ZAR" to "South African Rand",
    "PLN" to "Polish Zloty",
    "DKK" to "Danish Krone",
    "THB" to "Thai Baht",
    "MYR" to "Malaysian Ringgit",
    "IDR" to "Indonesian Rupiah",
    "HUF" to "Hungarian Forint",
    "CZK" to "Czech Koruna",
    "ILS" to "Israeli Shekel",
    "PHP" to "Philippine Peso",
    "RON" to "Romanian Leu",
    "ISK" to "Icelandic Krona",
    "BGN" to "Bulgarian Lev"
)

// this maps currency codes to country codes for flag images
// using flagcdn.com to get flag images
val currencyToCountry = mapOf(
    "USD" to "us",
    "EUR" to "eu",
    "GBP" to "gb",
    "JPY" to "jp",
    "AUD" to "au",
    "CAD" to "ca",
    "CHF" to "ch",
    "CNY" to "cn",
    "SEK" to "se",
    "NZD" to "nz",
    "MXN" to "mx",
    "SGD" to "sg",
    "HKD" to "hk",
    "NOK" to "no",
    "KRW" to "kr",
    "TRY" to "tr",
    "INR" to "in",
    "RUB" to "ru",
    "BRL" to "br",
    "ZAR" to "za",
    "PLN" to "pl",
    "DKK" to "dk",
    "THB" to "th",
    "MYR" to "my",
    "IDR" to "id",
    "HUF" to "hu",
    "CZK" to "cz",
    "ILS" to "il",
    "PHP" to "ph",
    "RON" to "ro",
    "ISK" to "is",
    "BGN" to "bg"
)