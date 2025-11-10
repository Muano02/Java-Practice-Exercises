# Inventory Console App (Java)
A small Java console application that demonstrates arrays, loops, inheritance, constructors, and information hiding, and prints a text-based report. Includes JUnit 5 unit tests.

## How to build & run

### With Maven
1. Ensure you have Java 17+ and Maven installed.
2. From the project root:
```bash
mvn -q -DskipTests compile
mvn -q test
mvn -q exec:java -Dexec.mainClass="com.example.inventory.Main"
```
You can also simply run `mvn -q exec:java` because the `exec-maven-plugin` is configured.

### Without Maven (manual)
```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out com.example.inventory.Main
```

## Features
- Array-based storage of `Product` objects (no collections).
- Inheritance: `PerishableProduct` and `NonPerishableProduct` extend `Product`.
- Constructors and encapsulation via private fields + getters/setters.
- Looped console menu: add, list, search, update, delete, and print boxed report.
- Unit tests validate core functionality.

## Marking Criteria mapping
- Variables declared: throughout classes and methods.
- Console layout: menu & tidy "box" report in console.
- Arrays, loops, inheritance, constructors, information hiding: implemented.
- Good practices: comments, clear methods, separation of concerns.
- Creative: perishable vs non-perishable with expiry/warranty and valuation.
- Unit tests: JUnit 5 tests for manager, perishable logic, and report formatting.
