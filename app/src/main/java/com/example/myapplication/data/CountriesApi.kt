package com.example.myapplication.data

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CountriesApi {

    @GET("v3.1/all")
    suspend fun getCountries(
        @Query("fields")
        fields: String = "name,capital,region,flags",
    ): List<CountryDto>

    @GET("v3.1/name/{name}")
    suspend fun getCountryByName(
        @Path("name") name: String,
        @Query("fields") fields: String = "name,capital,region,flags",
    ): List<CountryDto>
}