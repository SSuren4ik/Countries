package com.example.myapplication.domain

class GetCountryByNameUseCase(
    private val repository: CountriesRepository
) {

    suspend operator fun invoke(name: String): CountryModel? {
        return repository.getCountryByName(name)
    }
}