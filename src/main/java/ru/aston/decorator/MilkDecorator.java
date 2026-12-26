package ru.aston.decorator;

public class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public int cost() {
        return super.cost() + 30;
    }

    @Override
    public String name() {
        return super.name() + " + молоко";
    }
}
