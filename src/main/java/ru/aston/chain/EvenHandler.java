package ru.aston.chain;

public class EvenHandler extends Handler {

    @Override
    protected boolean check(int number) {
        if (number % 2 != 0) {
            System.out.println(number + " — нечётное, остановлено");
            return false;
        }
        System.out.println(number + " — чётное, дальше");
        return true;
    }
}
