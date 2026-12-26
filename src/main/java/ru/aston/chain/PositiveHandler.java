package ru.aston.chain;

public class PositiveHandler extends Handler {

    @Override
    protected boolean check(int number) {
        if (number <= 0) {
            System.out.println(number + " — не положительное, остановлено");
            return false;
        }
        System.out.println(number + " — положительное, дальше");
        return true;
    }
}
