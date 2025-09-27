package com.example.androidvibecoding.models;

import java.util.List;

public class Pokemon {
    private int height;
    private int weight;
    private List<Ability> abilities;
    private List<Stat> stats;
    private Sprites sprites;
    private List<Type> types;

    // Getters
    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    public List<Ability> getAbilities() {
        return abilities;
    }

    public List<Stat> getStats() {
        return stats;
    }

    public Sprites getSprites() {
        return sprites;
    }

    public List<Type> getTypes() {
        return types;
    }

    // Inner classes for nested JSON objects
    public static class Ability {
        private AbilityInfo ability;

        public AbilityInfo getAbility() {
            return ability;
        }

        public static class AbilityInfo {
            private String name;

            public String getName() {
                return name;
            }
        }
    }

    public static class Stat {
        private int base_stat;
        private StatInfo stat;

        public int getBase_stat() {
            return base_stat;
        }

        public StatInfo getStat() {
            return stat;
        }

        public static class StatInfo {
            private String name;

            public String getName() {
                return name;
            }
        }
    }

    public static class Sprites {
        private String front_default;

        public String getFront_default() {
            return front_default;
        }
    }

    public static class Type {
        private TypeInfo type;

        public TypeInfo getType() {
            return type;
        }

        public static class TypeInfo {
            private String name;

            public String getName() {
                return name;
            }
        }
    }
}
