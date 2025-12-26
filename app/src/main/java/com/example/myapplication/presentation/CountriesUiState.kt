package com.example.myapplication.presentation

import com.example.myapplication.domain.CountryModel


sealed interface CountriesUiState {
    object Loading : CountriesUiState
    data class Success(val countries: List<CountryModel>) : CountriesUiState
    data class Error(val message: String) : CountriesUiState
}

sealed interface CountriesEvent {
    data class OnCountryClick(val country: CountryModel) : CountriesEvent
    object OnRetryClick : CountriesEvent
}
