package com.example.myapplication.data

import com.example.myapplication.domain.CountriesRepository
import com.example.myapplication.domain.CountryModel
import javax.inject.Inject

class CountriesRepositoryImpl @Inject constructor(
    private val storage: CountriesStorage,
) : CountriesRepository {


    override suspend fun getCountries(): List<CountryModel> {
        return storage.getCountries().map { it.toUiModel() }
    }

    override suspend fun getCountryByName(name: String): CountryModel? {
        return storage.getCountryByName(name)?.toUiModel()
    }
}

internal fun CountryDto.toUiModel(): CountryModel =
    CountryModel(
        name = name.common,
        capital = capital?.firstOrNull().orEmpty(),
        region = region.orEmpty(),
        flagUrl = flags.png
    )