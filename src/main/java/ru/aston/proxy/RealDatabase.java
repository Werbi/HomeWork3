package ru.aston.proxy;

public class RealDatabase implements Database {

    @Override
    public String get(String key) {
        System.out.println("База: читаю " + key);
        return "данные для " + key;
    }
}
