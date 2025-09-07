class Triangle(name: String) : Shape(name) {
    private var a: Double = 0.0
    private var b: Double = 0.0
    private var c: Double = 0.0

    fun setDimensions(a: Double, b: Double, c: Double) {
        this.a = a; this.b = b; this.c = c
    }

    override fun printDimensions() {
        println("Triangle Dimensions: a = $a, b = $b, c = $c")
    }

    override fun getArea(): Double {
        val s = (a + b + c) / 2.0
        return Math.sqrt(s * (s - a) * (s - b) * (s - c))
    }
}
