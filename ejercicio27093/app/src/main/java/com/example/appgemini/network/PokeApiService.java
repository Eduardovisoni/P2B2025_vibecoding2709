package com.example.appgemini.network;

import com.example.appgemini.model.PokemonResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface PokeApiService {
    @GET("pokemon/{name}")
    Call<PokemonResponse> getPokemonByName(@Path("name") String name);
}
