package com.example.appgemini.model;

import com.google.gson.annotations.SerializedName;

public class PokemonResponse {
    private int id;
    private String name;
    private Sprites sprites;
    private int weight;
    private int height;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Sprites getSprites() {
        return sprites;
    }

    public int getWeight() {
        return weight;
    }

    public int getHeight() {
        return height;
    }

    public class Sprites {
        @SerializedName("front_default")
        private String frontDefault;

        public String getFrontDefault() {
            return frontDefault;
        }
    }
}
