package com.example.appgrock.model;

import java.util.List;

public class Pokemon {
    private int id;
    private String name;
    private int height;
    private int weight;
    private List<Type> types;
    private List<Ability> abilities;
    private List<Stat> stats;
    private Sprites sprites;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    public List<Type> getTypes() {
        return types;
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

    public static class Type {
        private TypeDetail type;

        public TypeDetail getType() {
            return type;
        }

        public static class TypeDetail {
            private String name;

            public String getName() {
                return name;
            }
        }
    }

    public static class Ability {
        private AbilityDetail ability;

        public AbilityDetail getAbility() {
            return ability;
        }

        public static class AbilityDetail {
            private String name;

            public String getName() {
                return name;
            }
        }
    }

    public static class Stat {
        private int base_stat;
        private StatDetail stat;

        public int getBase_stat() {
            return base_stat;
        }

        public StatDetail getStat() {
            return stat;
        }

        public static class StatDetail {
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
}