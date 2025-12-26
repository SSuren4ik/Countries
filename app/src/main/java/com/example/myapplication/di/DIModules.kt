package com.countries.di

import com.countries.data.CountriesApi
import com.countries.data.CountriesRepositoryImpl
import com.countries.data.CountriesStorage
import com.countries.data.CountriesStorageImpl
import com.countries.domain.CountriesRepository
import com.countries.domain.GetCountriesUseCase
import com.countries.domain.GetCountryByNameUseCase
import com.countries.utils.CountriesRouter
import com.countries.utils.CountriesRouterImpl
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
class ConfigModule {

    @Provides
    @Named("countriesBaseUrl")
    fun provideBaseUrl(): String = "https://restcountries.com/"
//    @Named("countriesBaseUrl")
//    fun provideBaseUrl(): String = BuildConfig.COUNTRIES_BASE_URL
}

@Module
class NetworkModule {

    @Provides
    @Singleton
    fun provideCountriesApi(
        @Named("countriesBaseUrl") baseUrl: String,
    ): CountriesApi {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CountriesApi::class.java)
    }
}

@Module
class RepositoryModule {

    @Provides
    @Singleton
    fun provideCountriesStorage(
        api: CountriesApi
    ): CountriesStorage = CountriesStorageImpl(api)

    @Provides
    @Singleton
    fun provideCountriesRepository(
        storage: CountriesStorage
    ): CountriesRepository = CountriesRepositoryImpl(storage)

    @Provides
    fun provideGetCountriesUseCase(
        countriesRepository: CountriesRepository,
    ): GetCountriesUseCase = GetCountriesUseCase(countriesRepository)

    @Provides
    fun provideGetCountryByNameUseCase(
        countriesRepository: CountriesRepository,
    ): GetCountryByNameUseCase = GetCountryByNameUseCase(countriesRepository)
}

@Module
class NavigationModule {

    @Provides
    fun provideCountriesRouter(
    ): CountriesRouter {
        return CountriesRouterImpl()
    }
}