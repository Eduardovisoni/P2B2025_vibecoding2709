package com.example.appgemini.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.appgemini.model.PokemonResponse;
import com.example.appgemini.repository.PokemonRepository;

public class PokemonViewModel extends ViewModel {
    private MutableLiveData<PokemonResponse> pokemonResponseLiveData;
    private MutableLiveData<String> errorLiveData;
    private PokemonRepository pokemonRepository;

    public PokemonViewModel() {
        pokemonRepository = new PokemonRepository();
        pokemonResponseLiveData = new MutableLiveData<>();
        errorLiveData = new MutableLiveData<>();
    }

    public LiveData<PokemonResponse> getPokemonResponseLiveData() {
        return pokemonResponseLiveData;
    }

    public LiveData<String> getErrorLiveData() {
        return errorLiveData;
    }

    public void searchPokemon(String name) {
        errorLiveData.setValue("Loading...");
        pokemonRepository.getPokemonByName(name, pokemonResponseLiveData, errorLiveData);
    }
}
