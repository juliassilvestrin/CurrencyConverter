package com.example.currencygo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.currencygo.data.CurrencyRepository
//factory
//had to tell it how to create build cause the param

//helps create the viewmodel with the repository
//i need this because the viewmodel has a parameter
class ViewModelCreate(
    private val repository: CurrencyRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST") //so i dont get warnings
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CurrencyViewModel::class.java)) {
            return CurrencyViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}