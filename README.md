# Notification System: Method Chaining (JavaBasics_Task_375_V0.1)

## 📖 Description
Code reuse can be achieved not only through inheritance but also by defining composite logic within interfaces. This project demonstrates how a **Default Method** can call an **Abstract Method** within the same interface. By defining `printTwice()` in the `Printer` contract, we provide a pre-built algorithm that depends on the concrete implementation of `print()`. This ensures that any new printer type automatically gains "doubling" capabilities without additional coding.

## 📋 Requirements Compliance
- **Abstract Contract**: Defined the `print(String message)` method as the primary action.
- **Composite Default Logic**: Implemented `printTwice()` to invoke the abstract `print()` method twice.
- **Concrete Implementation**: Developed `ConsolePrinter` to handle standard system output.
- **Functional Testing**: Verified the doubling logic by outputting "Java" twice through a single method call.

## 🚀 Architectural Stack
- Java 8+ (Default Methods, Interface Composition)

## 🏗️ Implementation Details
- **Printer**: The interface acting as a smart functional blueprint.
- **ConsolePrinter**: A concrete implementation for console-based output.
- **PrinterLauncherApp**: The test harness for validating the doubling mechanism.

## 📋 Expected result
```text
Java
Java
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_375/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                   ├── app/
    │                   │   └── PrinterLauncherApp.java
    │                   └── printer/
    │                       ├── contracts/
    │                       │   └── Printer.java
    │                       └── modules/
    │                           └── ConsolePrinter.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.printer.modules.ConsolePrinter;

public class PrinterLauncherApp {

    public static void main(String[] args) {
        ConsolePrinter printer = new ConsolePrinter();
        printer.printTwice("Java");
    }
}
```
```java
package com.yurii.pavlenko.printer.contracts;

public interface Printer {

    void print(String message);

    default void printTwice(String message) {
        print(message);
        print(message);
    }
}
```
```java
package com.yurii.pavlenko.printer.modules;

import com.yurii.pavlenko.printer.contracts.Printer;

public class ConsolePrinter implements Printer {

    @Override
    public void print(String message) {
        System.out.println(message);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
