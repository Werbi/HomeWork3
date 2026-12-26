package ru.aston.chain;

public abstract class Handler {

    private Handler next;

    public Handler link(Handler next) {
        this.next = next;
        return next;
    }

    public void handle(int number) {
        if (!check(number)) {
            return;
        }
        if (next != null) {
            next.handle(number);
        }
    }

    protected abstract boolean check(int number);
}
