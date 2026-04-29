package com.example.currencygo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencygo.data.Currency
import com.example.currencygo.data.CurrencyRepository
import com.example.currencygo.data.FavoritePair
import com.example.currencygo.data.currencyNames
import com.example.currencygo.data.currencyToCountry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

//app state and logic
//setting everything to defaultish
//ui observes
//stateflows
class CurrencyViewModel(
    private val repository: CurrencyRepository
) : ViewModel() {

    //list of all currencies from the api
    private val _currencies = MutableStateFlow<List<Currency>>(emptyList())
    val currencies: StateFlow<List<Currency>> = _currencies

    //loading state so i can show a spinner
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    //error message if something goes wrong
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    //the currently selected from
    private val _fromCurrency = MutableStateFlow("USD")
    val fromCurrency: StateFlow<String> = _fromCurrency

    //the currently selected to
    private val _toCurrency = MutableStateFlow("EUR")
    val toCurrency: StateFlow<String> = _toCurrency

    //the amount to convert
    private val _amount = MutableStateFlow("1")
    val amount: StateFlow<String> = _amount

    //the conversion result
    private val _result = MutableStateFlow(0.0)
    val result: StateFlow<Double> = _result

    //list of favorite pairs from the database
    private val _favorites = MutableStateFlow<List<FavoritePair>>(emptyList())
    val favorites: StateFlow<List<FavoritePair>> = _favorites

    init {
        //load currencies when viewmodel is created
        loadCurrencies()
        observeFavorites()
    }


    //calls repo
    //convert
    fun loadCurrencies() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val response = repository.getLatestRates("USD")
                //convert the api response to a list of currency objects
                val currencyList = response.rates.map { (code, rate) ->
                    Currency(
                        code = code,
                        name = currencyNames[code] ?: code,
                        rate = rate,
                        countryCode = currencyToCountry[code] ?: "us"
                    )
                }.sortedBy { it.code }

                //add usd to the list since it base but it is not in the list
                val usd = Currency("USD", "US Dollar", 1.0, "us")
                _currencies.value = listOf(usd) + currencyList

                //calculate initial conversion
                calculateConversion()
            } catch (e: Exception) {
                _error.value = "failed to load currencies: ${e.message}"
            }
            _isLoading.value = false
        }
    }

    //observe favorites
    //sends new list so ui is updated
    private fun observeFavorites() {
        viewModelScope.launch {
            repository.getAllFavorites()
                .catch { e ->
                    _error.value = "failed to load favorites: ${e.message}"
                }
                .collect { favoriteList ->
                    _favorites.value = favoriteList
                }
        }
    }

    //set the from currency
    fun setFromCurrency(code: String) {
        _fromCurrency.value = code
        calculateConversion()
    }

    //set the to currency
    fun setToCurrency(code: String) {
        _toCurrency.value = code
        calculateConversion()
    }

    //set the amount to convert
    fun setAmount(newAmount: String) {
        _amount.value = newAmount
        calculateConversion()
    }

    //swap from and to currencies
    fun swapCurrencies() {
        val temp = _fromCurrency.value
        _fromCurrency.value = _toCurrency.value
        _toCurrency.value = temp
        calculateConversion()
    }

    //conversion math
    private fun calculateConversion() {
        val fromRate = _currencies.value.find { it.code == _fromCurrency.value }?.rate ?: 1.0
        val toRate = _currencies.value.find { it.code == _toCurrency.value }?.rate ?: 1.0
        val amountValue = _amount.value.toDoubleOrNull() ?: 0.0

        // convert first to dollar because the api compares all the reates to dollars
        _result.value = (amountValue / fromRate) * toRate
    }

    //add current pair to favorites
    fun addToFavorites() {
        viewModelScope.launch {
            repository.addFavorite(_fromCurrency.value, _toCurrency.value)
        }
    }

    //delete a favorite pair
    fun deleteFavorite(favoritePair: FavoritePair) {
        viewModelScope.launch {
            repository.deleteFavorite(favoritePair)
        }
    }

    //load a favorite pair to convert
    fun loadFavoritePair(favoritePair: FavoritePair) {
        _fromCurrency.value = favoritePair.fromCurrency
        _toCurrency.value = favoritePair.toCurrency
        calculateConversion()
    }
}