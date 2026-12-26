package ru.aston.builder;

public class Pizza {

    private final int size;
    private final boolean cheese;
    private final boolean pepperoni;

    private Pizza(Builder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
    }

    @Override
    public String toString() {
        return "Пицца " + size + " см"
                + (cheese ? ", сыр" : "")
                + (pepperoni ? ", пепперони" : "");
    }

    public static class Builder {

        private final int size;
        private boolean cheese;
        private boolean pepperoni;

        public Builder(int size) {
            this.size = size;
        }

        public Builder cheese() {
            this.cheese = true;
            return this;
        }

        public Builder pepperoni() {
            this.pepperoni = true;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}
