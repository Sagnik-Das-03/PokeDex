package com.sd.pokedex.di

import android.app.Application
import com.sd.pokedex.data.remote.PokeApi
import com.sd.pokedex.data.repository.PokemonRepository
import com.sd.pokedex.presentation.pokemonlist.PokemonListViewModel
import com.sd.pokedex.util.Constants
import com.sd.pokedex.presentation.pokemondetail.PokemonDetailViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import timber.log.Timber

class App :  Application() {
    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
        startKoin {
           modules(
               module {
                   viewModel {
                       PokemonListViewModel(repository = get())
                   }
                   viewModel {
                       PokemonDetailViewModel(repository = get())
                   }
                   single {
                       Retrofit.Builder()
                           .baseUrl(Constants.BASE_URL)
                           .addConverterFactory(GsonConverterFactory.create())
                           .build()
                           .create(PokeApi::class.java)
                   }
                   single {
                       PokemonRepository(api = get())
                   }
               }
           )
        }
    }
}