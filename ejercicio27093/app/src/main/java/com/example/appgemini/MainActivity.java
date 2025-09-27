package com.example.appgemini;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.example.appgemini.viewmodel.PokemonViewModel;

public class MainActivity extends AppCompatActivity {

    private PokemonViewModel pokemonViewModel;
    private EditText pokemonNameEditText;
    private Button searchPokemonButton;
    private ProgressBar loadingProgressBar;
    private LinearLayout resultsContainer;
    private ImageView pokemonImageView;
    private TextView pokemonNameTextView;
    private TextView pokemonIdTextView;
    private TextView pokemonWeightTextView;
    private TextView pokemonHeightTextView;
    private TextView statusTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pokemonViewModel = new ViewModelProvider(this).get(PokemonViewModel.class);

        pokemonNameEditText = findViewById(R.id.pokemon_name_edit_text);
        searchPokemonButton = findViewById(R.id.search_pokemon_button);
        loadingProgressBar = findViewById(R.id.loading_progress_bar);
        resultsContainer = findViewById(R.id.results_container);
        pokemonImageView = findViewById(R.id.pokemon_image_view);
        pokemonNameTextView = findViewById(R.id.pokemon_name_text_view);
        pokemonIdTextView = findViewById(R.id.pokemon_id_text_view);
        pokemonWeightTextView = findViewById(R.id.pokemon_weight_text_view);
        pokemonHeightTextView = findViewById(R.id.pokemon_height_text_view);
        statusTextView = findViewById(R.id.status_text_view);

        searchPokemonButton.setOnClickListener(v -> {
            String pokemonName = pokemonNameEditText.getText().toString().toLowerCase();
            if (!pokemonName.isEmpty()) {
                pokemonViewModel.searchPokemon(pokemonName);
            }
        });

        pokemonViewModel.getPokemonResponseLiveData().observe(this, pokemonResponse -> {
            loadingProgressBar.setVisibility(View.GONE);
            if (pokemonResponse != null) {
                resultsContainer.setVisibility(View.VISIBLE);
                statusTextView.setVisibility(View.GONE);
                Glide.with(this).load(pokemonResponse.getSprites().getFrontDefault()).into(pokemonImageView);
                pokemonNameTextView.setText("Name: " + pokemonResponse.getName());
                pokemonIdTextView.setText("ID: " + pokemonResponse.getId());
                pokemonWeightTextView.setText("Weight: " + pokemonResponse.getWeight());
                pokemonHeightTextView.setText("Height: " + pokemonResponse.getHeight());
            } else {
                resultsContainer.setVisibility(View.GONE);
                statusTextView.setVisibility(View.VISIBLE);
            }
        });

        pokemonViewModel.getErrorLiveData().observe(this, error -> {
            loadingProgressBar.setVisibility(View.VISIBLE);
            resultsContainer.setVisibility(View.GONE);
            statusTextView.setVisibility(View.VISIBLE);
            statusTextView.setText(error);
        });
    }
}
