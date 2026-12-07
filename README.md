# Java OOP Shapes — Geometry Calculator

A console application in Java that shows the four pillars of object-oriented programming through geometric shapes. You add shapes from a menu, and the program prints each shape's area and perimeter, then the total area of everything you added.

## Features

- Menu to create a **Circle**, **Rectangle**, **Square** or **Triangle**, each with a color
- Area and perimeter for every shape (the triangle uses Heron's formula)
- "Show all shapes" lists every shape added and sums their areas
- Input validation: negative or zero sizes are rejected, and the triangle checks that its three sides can actually form a triangle
- Wrong input (letters instead of numbers) is caught without crashing

## OOP concepts used

| Concept | Where |
|---|---|
| **Abstraction** | `Shape` is an abstract class with abstract `getArea()` and `getPerimeter()` |
| **Inheritance** | `Circle`, `Rectangle`, `Square` and `Triangle` extend `Shape` |
| **Encapsulation** | Private fields with getters and validating setters |
| **Polymorphism** | One `ArrayList<Shape>` holds every shape type; `displayInfo()` is overridden |

## Run

Requires JDK 8 or newer.

```bash
javac *.java
java Main
```

## Files

```
Shape.java      abstract parent class
Circle.java     radius
Rectangle.java  width × height
Square.java     side
Triangle.java   three sides, Heron's formula
Main.java       menu and program loop
```
