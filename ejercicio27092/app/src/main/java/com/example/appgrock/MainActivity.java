package com.example.appgrock;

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
import com.example.appgrock.model.Pokemon;
import com.example.appgrock.network.ApiClient;
import com.example.appgrock.network.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private EditText pokemonNameEditText;
    private Button searchButton;
    private ImageView pokemonImageView;
    private TextView pokemonInfoTextView;
    private ProgressBar progressBar;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pokemonNameEditText = findViewById(R.id.pokemonNameEditText);
        searchButton = findViewById(R.id.searchButton);
        pokemonImageView = findViewById(R.id.pokemonImageView);
        pokemonInfoTextView = findViewById(R.id.pokemonInfoTextView);
        progressBar = findViewById(R.id.progressBar);

        apiService = ApiClient.getClient().create(ApiService.class);

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String pokemonName = pokemonNameEditText.getText().toString().toLowerCase();
                if (!pokemonName.isEmpty()) {
                    searchPokemon(pokemonName);
                }
            }
        });
    }

    private void searchPokemon(String name) {
        progressBar.setVisibility(View.VISIBLE);
        pokemonInfoTextView.setText("");
        pokemonImageView.setImageDrawable(null);

        apiService.getPokemon(name).enqueue(new Callback<Pokemon>() {
            @Override
            public void onResponse(Call<Pokemon> call, Response<Pokemon> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    Pokemon pokemon = response.body();
                    displayPokemonInfo(pokemon);
                } else {
                    Toast.makeText(MainActivity.this, R.string.error_message, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Pokemon> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, R.string.error_message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayPokemonInfo(Pokemon pokemon) {
        StringBuilder info = new StringBuilder();
        info.append("ID: ").append(pokemon.getId()).append("\n");
        info.append("Altura: ").append(pokemon.getHeight() / 10.0).append(" m\n");
        info.append("Peso: ").append(pokemon.getWeight() / 10.0).append(" kg\n");

        info.append("Tipos: ");
        for (Pokemon.Type type : pokemon.getTypes()) {
            info.append(type.getType().getName()).append(", ");
        }
        info.delete(info.length() - 2, info.length()).append("\n");

        info.append("Habilidades: ");
        for (Pokemon.Ability ability : pokemon.getAbilities()) {
            info.append(ability.getAbility().getName()).append(", ");
        }
        info.delete(info.length() - 2, info.length()).append("\n");

        info.append("Estadísticas Base:\n");
        for (Pokemon.Stat stat : pokemon.getStats()) {
            info.append("  ").append(stat.getStat().getName()).append(": ").append(stat.getBase_stat()).append("\n");
        }

        pokemonInfoTextView.setText(info.toString());

        Glide.with(this)
                .load(pokemon.getSprites().getFront_default())
                .into(pokemonImageView);
    }
}
