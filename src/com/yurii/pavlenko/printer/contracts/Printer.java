package com.yurii.pavlenko.printer.contracts;

/**
 * Interface defining a message output contract with composite behavior.
 */
public interface Printer {

    /**
     * Primary abstract method for outputting a message.
     */
    void print(String message);

    /**
     * Default method that leverages the abstract print method to double output.
     */
    default void printTwice(String message) {
        print(message);
        print(message);
    }
}