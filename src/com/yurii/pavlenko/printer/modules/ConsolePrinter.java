package com.yurii.pavlenko.printer.modules;

import com.yurii.pavlenko.printer.contracts.Printer;

/**
 * Concrete implementation that directs messages to the standard console.
 */
public class ConsolePrinter implements Printer {

    @Override
    public void print(String message) {
        System.out.println(message);
    }
}