fun main() {
    val square = Square("Square")
    val circle = Circle("Circle")
    val triangle = Triangle("Triangle")
    val eqTriangle = EquilateralTriangle("Equilateral Triangle")

    println("Enter dimensions for the square (length and height):")
    val (l, h) = readLine()!!.split(" ").map { it.toDouble() }
    square.setDimensions(l, h)

    println("Enter radius for the circle:")
    val r = readLine()!!.toDouble()
    circle.setDimensions(r)

    println("Enter 3 sides for the triangle:")
    val (a, b, c) = readLine()!!.split(" ").map { it.toDouble() }
    triangle.setDimensions(a, b, c)

    println("Enter side for the equilateral triangle:")
    val s = readLine()!!.toDouble()
    eqTriangle.setDimensions(s)

    val shapes: List<Shape> = listOf(square, circle, triangle, eqTriangle)

    println("\n--- Shape Details ---")
    for (shape in shapes) {
        println("Shape: ${shape.name}")
        shape.printDimensions()
        println("Area: ${shape.getArea()}\n")
    }
}
