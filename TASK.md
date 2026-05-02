### You're developing a notification system that sometimes needs to send the same message twice to get the user's attention. You have a basic way to send a message, but you want to provide a convenient "doubling" function directly in your system contract.

#### Define a Printer interface with an abstract method, print(String message). Add a default method, printTwice(String message), that will use print(message) to print the same message twice. Then create a ConsolePrinter class, which will be a concrete implementation of Printer and will simply print the passed message to the console. In the main program, create a ConsolePrinter object and call its printTwice("Java") method to see the message duplicated.

```java
public class PrinterLauncherApp {
    public static void main(String[] args) {
        // Create a concrete implementation of the Printer interface
        ConsolePrinter printer = new ConsolePrinter();

        // Call the interface's default method, which prints the message twice
        printer.printTwice("Java");
    }
}
```
