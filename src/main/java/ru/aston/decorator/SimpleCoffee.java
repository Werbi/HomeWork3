package ru.aston.decorator;

public class SimpleCoffee implements Coffee {

    @Override
    public int cost() {
        return 100;
    }

    @Override
    public String name() {
        return "Кофе";
    }
}
