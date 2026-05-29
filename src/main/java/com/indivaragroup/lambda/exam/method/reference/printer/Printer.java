package com.indivaragroup.lambda.exam.method.reference.printer;

import java.util.function.Consumer;

public class Printer {
    private String prefix;

    public Printer(String prefix) {
        this.prefix = prefix;
    }

    public void print(String message) {
        System.out.println(prefix + ": " + message);
    }
}





