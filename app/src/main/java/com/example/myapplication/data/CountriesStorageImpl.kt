package com.example.myapplication.data

import javax.inject.Inject

class CountriesStorageImpl @Inject constructor(
    private val api: CountriesApi,
) : CountriesStorage {

    override suspend fun getCountries(): List<CountryDto> {
        return api.getCountries()
    }

    override suspend fun getCountryByName(name: String): CountryDto? {
        return api.getCountryByName(name).firstOrNull()
    }
}