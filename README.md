# Simple JavaFX Calculator

A basic calculator built with JavaFX. Supports addition, subtraction, multiplication, and division.  

## Features
- Clear button (C)
- Basic arithmetic: +, -, *, /
- Decimal results (shows integer without .0 when possible)
- Error message when dividing by zero

## Requirements
- Java 11 or later (with JavaFX included or added as a module)
- If using standalone JavaFX, add the required VM options (e.g., `--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls`)

## How to Compile & Run

### Using Command Line (with JavaFX SDK)
```bash
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls calculator/Calculator.java
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls calculator.Calculator