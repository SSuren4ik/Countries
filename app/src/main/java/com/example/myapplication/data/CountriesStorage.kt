package com.example.myapplication.data

interface CountriesStorage {

    suspend fun getCountries(): List<CountryDto>

    suspend fun getCountryByName(name: String): CountryDto?
}