package com.example.myapplication.domain

class GetCountriesUseCase(
    private val repository: CountriesRepository
) {

    suspend operator fun invoke(): List<CountryModel> {
        return repository.getCountries()
    }
}