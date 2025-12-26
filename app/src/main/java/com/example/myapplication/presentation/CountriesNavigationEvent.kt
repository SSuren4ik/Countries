package com.example.myapplication.presentation

import com.example.myapplication.domain.CountryModel

sealed interface CountriesNavigationEvent {

    data class OpenCountryDetails(
        val country: CountryModel
    ) : CountriesNavigationEvent
}
