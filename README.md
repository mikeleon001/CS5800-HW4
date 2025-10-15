# Homework 4 - Structural Design Patterns

This project implements two structural design patterns in Java: **Bridge Pattern** and **Decorator Pattern**.

## Files Included
- `BridgePatternDemo.java` - Bridge pattern implementation with driver program
- `BridgePatternTest.java` - JUnit tests for Bridge pattern
- `DecoratorPatternDemo.java` - Decorator pattern implementation with driver program
- `DecoratorPatternTest.java` - JUnit tests for Decorator pattern
- `junit-4.13.2.jar` - JUnit library
- `hamcrest-core-1.3.jar` - Hamcrest library (required by JUnit)

## How to Compile and Run

### Compile the main programs:
```bash
javac BridgePatternDemo.java
javac DecoratorPatternDemo.java
```

### Run the driver programs:
```bash
java BridgePatternDemo
java DecoratorPatternDemo
```

### Compile the test files:
```bash
javac -cp .:junit-4.13.2.jar:hamcrest-core-1.3.jar BridgePatternTest.java
javac -cp .:junit-4.13.2.jar:hamcrest-core-1.3.jar DecoratorPatternTest.java
```

**Note for Windows users:** Replace `:` with `;` in the classpath:
```bash
javac -cp .;junit-4.13.2.jar;hamcrest-core-1.3.jar BridgePatternTest.java
```

### Run the tests:
```bash
java -cp .:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore BridgePatternTest
java -cp .:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore DecoratorPatternTest
```

## Pattern Descriptions

### Bridge Pattern
Implements a payment notification system where payment types (Online, Cash on Delivery, Bitcoin) can be combined with different notification channels (Email, SMS, Push) independently.

### Decorator Pattern
Implements a restaurant order system where food items (Burger, Fries, Hot Dog) can be decorated with toppings (Cheese, Ketchup, Onions) and loyalty discounts can be applied to orders.
