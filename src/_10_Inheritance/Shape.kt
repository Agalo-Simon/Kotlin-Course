package _10_Inheritance
//=========abstract classes=========
abstract class Shape {
  abstract fun calculateArea(): Double
}

class Circle(val radius: Double): Shape(){
  override fun calculateArea(): Double {
    return Math.PI* radius *radius
  }
}

fun main() {
  val  circle = Circle(7.0)

  println("${circle.calculateArea()}")

}