package _10_Inheritance

interface Shapes {
  fun calculateArea(): Double
}

class Circles(val radius: Double): Shapes {
  override fun calculateArea(): Double {
  return Math.PI* radius *radius
  }
}

fun main() {
  val circle = Circles(4.0)
  println("The circle of the area is: ${circle.calculateArea()}")
}