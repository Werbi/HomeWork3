package ru.aston.decorator;

public class SugarDecorator extends CoffeeDecorator {

    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public int cost() {
        return super.cost() + 10;
    }

    @Override
    public String name() {
        return super.name() + " + сахар";
    }
}
