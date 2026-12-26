package ru.aston;

import ru.aston.adapter.OldPrinter;
import ru.aston.adapter.Printer;
import ru.aston.adapter.PrinterAdapter;
import ru.aston.builder.Pizza;
import ru.aston.chain.BigHandler;
import ru.aston.chain.EvenHandler;
import ru.aston.chain.Handler;
import ru.aston.chain.PositiveHandler;
import ru.aston.decorator.Coffee;
import ru.aston.decorator.MilkDecorator;
import ru.aston.decorator.SimpleCoffee;
import ru.aston.decorator.SugarDecorator;
import ru.aston.proxy.CacheProxy;
import ru.aston.proxy.Database;
import ru.aston.strategy.CardPayment;
import ru.aston.strategy.CashPayment;
import ru.aston.strategy.Checkout;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Стратегия (Strategy) ===");
        Checkout checkout = new Checkout();
        checkout.setStrategy(new CardPayment());
        checkout.pay(1500);
        checkout.setStrategy(new CashPayment());
        checkout.pay(999);

        System.out.println("\n=== Цепочка обязанностей (Chain of Responsibility) ===");
        Handler positive = new PositiveHandler();
        positive.link(new EvenHandler()).link(new BigHandler());
        positive.handle(52);
        positive.handle(-5);
        positive.handle(7);
        positive.handle(150);

        System.out.println("\n=== Билдер (Builder) ===");
        Pizza pizza = new Pizza.Builder(30).cheese().pepperoni().build();
        System.out.println(pizza);

        System.out.println("\n=== Прокси (Proxy) ===");
        Database database = new CacheProxy();
        System.out.println(database.get("user:1"));
        System.out.println(database.get("user:2"));

        System.out.println("\n=== Декоратор (Decorator) ===");
        Coffee coffee = new SimpleCoffee();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.name() + " = " + coffee.cost() + " ₽");

        System.out.println("\n=== Адаптер (Adapter) ===");
        Printer printer = new PrinterAdapter(new OldPrinter());
        printer.print("Привет, мир!");
    }
}
