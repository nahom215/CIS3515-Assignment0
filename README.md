# Kotlin Shapes Project

This project demonstrates inheritance, interfaces, encapsulation, and polymorphism in Kotlin.

## Project Structure
- `Shape.kt`: Abstract base class for all shapes.
- `Dimensionable.kt`: Interface requiring `printDimensions()`.
- `Square.kt`: Square implementation.
- `Circle.kt`: Circle implementation.
- `Triangle.kt`: Triangle implementation using Heron's formula.
- `EquilateralTriangle.kt`: Equilateral triangle implementation.
- `Main.kt`: Main program that creates shapes, asks for dimensions, and prints details.

## How to Run
1. Open the project in **IntelliJ IDEA**.
2. Make sure you have the Kotlin plugin installed.
3. Open `Main.kt`.
4. Run the `main()` function.

## Input Format
- Square: Enter two numbers separated by a space (length height).
- Circle: Enter one number (radius).
- Triangle: Enter three numbers separated by spaces (a b c).
- Equilateral Triangle: Enter one number (side).

## Example
```
Enter dimensions for the square (length and height):
5 4
Enter radius for the circle:
3
Enter 3 sides for the triangle:
3 4 5
Enter side for the equilateral triangle:
6

--- Shape Details ---
Shape: Square
Square Dimensions: length = 5.0, height = 4.0
Area: 20.0

Shape: Circle
Circle Dimensions: radius = 3.0
Area: 28.274333882308138

Shape: Triangle
Triangle Dimensions: a = 3.0, b = 4.0, c = 5.0
Area: 6.0

Shape: Equilateral Triangle
Equilateral Triangle Dimensions: side = 6.0
Area: 15.588457268119896
```

## Submission
- Commit and push the project to your GitHub repository.
- Submit the repository URL to Canvas.
