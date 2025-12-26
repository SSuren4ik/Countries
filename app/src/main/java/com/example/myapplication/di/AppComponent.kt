package com.example.myapplication.di

import android.app.Application
import com.countries.di.ConfigModule
import com.countries.di.NavigationModule
import com.countries.di.NetworkModule
import com.countries.di.RepositoryModule
import com.example.myapplication.presentation.MainActivity
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        ConfigModule::class,
        NetworkModule::class,
        RepositoryModule::class,
        NavigationModule::class
    ]
)
interface AppComponent {

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance application: Application): AppComponent
    }

    fun inject(activity: MainActivity)
//    fun inject(viewModel: CountriesViewModel)
}
