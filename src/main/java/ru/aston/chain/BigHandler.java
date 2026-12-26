package ru.aston.chain;

public class BigHandler extends Handler {

    @Override
    protected boolean check(int number) {
        System.out.println(number + " — прошло всю цепочку, число "
                + (number > 100 ? "большое" : "небольшое"));
        return true;
    }
}
