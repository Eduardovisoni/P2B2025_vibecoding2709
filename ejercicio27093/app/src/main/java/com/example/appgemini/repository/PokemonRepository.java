package com.example.appgemini.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.appgemini.model.PokemonResponse;
import com.example.appgemini.network.PokeApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class PokemonRepository {
    private static final String BASE_URL = "https://pokeapi.co/api/v2/";
    private PokeApiService pokeApiService;

    public PokemonRepository() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        pokeApiService = retrofit.create(PokeApiService.class);
    }

    public void getPokemonByName(String name, MutableLiveData<PokemonResponse> pokemonResponseLiveData, MutableLiveData<String> errorLiveData) {
        pokeApiService.getPokemonByName(name).enqueue(new Callback<PokemonResponse>() {
            @Override
            public void onResponse(Call<PokemonResponse> call, Response<PokemonResponse> response) {
                if (response.isSuccessful()) {
                    pokemonResponseLiveData.setValue(response.body());
                } else if (response.code() == 404) {
                    errorLiveData.setValue("Pokémon not found");
                } else {
                    errorLiveData.setValue("An error occurred");
                }
            }

            @Override
            public void onFailure(Call<PokemonResponse> call, Throwable t) {
                errorLiveData.setValue("Network error");
            }
        });
    }
}
