package com.example.myapplication.domain

interface CountriesRepository {

    suspend fun getCountries(): List<CountryModel>

    suspend fun getCountryByName(name: String): CountryModel?
}