package com.yurii.pavlenko.app;

import com.yurii.pavlenko.printer.modules.ConsolePrinter;

/**
 * Main application to demonstrate interface-level logic composition.
 */
public class PrinterLauncherApp {

    public static void main(String[] args) {
        ConsolePrinter printer = new ConsolePrinter();

        // Calling the default method which internally uses the implemented print()
        printer.printTwice("Java");
    }
}