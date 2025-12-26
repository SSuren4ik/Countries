package com.example.myapplication.data

import com.google.gson.annotations.SerializedName

data class CountryDto(
    @SerializedName("name")
    val name: NameDto,
    @SerializedName("capital")
    val capital: List<String>?,
    @SerializedName("region")
    val region: String?,
    @SerializedName("flags")
    val flags: FlagsDto,
)

data class NameDto(
    @SerializedName("common")
    val common: String,
)


data class FlagsDto(
    @SerializedName("png")
    val png: String,
    @SerializedName("svg")
    val svg: String,
)