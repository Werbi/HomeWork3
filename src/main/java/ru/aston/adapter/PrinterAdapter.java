package ru.aston.adapter;

public class PrinterAdapter implements Printer {

    private final OldPrinter oldPrinter;

    public PrinterAdapter(OldPrinter oldPrinter) {
        this.oldPrinter = oldPrinter;
    }

    @Override
    public void print(String text) {
        oldPrinter.printOld(text.toUpperCase());
    }
}
