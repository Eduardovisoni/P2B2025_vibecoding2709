package com.example.androidvibecoding;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.androidvibecoding.models.Pokemon;
import com.example.androidvibecoding.network.PokeApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPokemonName;
    private Button buttonSearch;
    private ImageView imageViewPokemon;
    private TextView textViewInfo;
    private ProgressBar progressBar;

    private PokeApiService pokeApiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPokemonName = findViewById(R.id.editTextPokemonName);
        buttonSearch = findViewById(R.id.buttonSearch);
        imageViewPokemon = findViewById(R.id.imageViewPokemon);
        textViewInfo = findViewById(R.id.textViewInfo);
        progressBar = findViewById(R.id.progressBar);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://pokeapi.co/api/v2/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        pokeApiService = retrofit.create(PokeApiService.class);

        buttonSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String pokemonName = editTextPokemonName.getText().toString().toLowerCase();
                if (!pokemonName.isEmpty()) {
                    searchPokemon(pokemonName);
                }
            }
        });
    }

    private void searchPokemon(String name) {
        progressBar.setVisibility(View.VISIBLE);
        textViewInfo.setText("");
        imageViewPokemon.setImageDrawable(null);

        pokeApiService.getPokemon(name).enqueue(new Callback<Pokemon>() {
            @Override
            public void onResponse(Call<Pokemon> call, Response<Pokemon> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    Pokemon pokemon = response.body();
                    displayPokemonInfo(pokemon);
                } else {
                    Toast.makeText(MainActivity.this, R.string.pokemon_not_found, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Pokemon> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayPokemonInfo(Pokemon pokemon) {
        StringBuilder info = new StringBuilder();
        info.append("Height: ").append(pokemon.getHeight()).append("\n");
        info.append("Weight: ").append(pokemon.getWeight()).append("\n\n");

        info.append("Abilities:\n");
        for (Pokemon.Ability ability : pokemon.getAbilities()) {
            info.append("- ").append(ability.getAbility().getName()).append("\n");
        }
        info.append("\n");

        info.append("Types:\n");
        for (Pokemon.Type type : pokemon.getTypes()) {
            info.append("- ").append(type.getType().getName()).append("\n");
        }
        info.append("\n");

        info.append("Stats:\n");
        for (Pokemon.Stat stat : pokemon.getStats()) {
            info.append("- ").append(stat.getStat().getName()).append(": ").append(stat.getBase_stat()).append("\n");
        }

        textViewInfo.setText(info.toString());

        Glide.with(this)
                .load(pokemon.getSprites().getFront_default())
                .into(imageViewPokemon);
    }
}
