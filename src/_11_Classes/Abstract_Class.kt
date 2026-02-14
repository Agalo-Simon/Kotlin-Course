package _11_Classes

abstract class Shape{
  abstract fun calculateArea(): Double
}

  class Circle(val radius: Double): Shape(){
    override fun calculateArea(): Double {
      return Math.PI*radius*radius
    }
}
class Square(val side: Double): Shape(){
    override fun calculateArea(): Double {
      return side * side;
    }
}

fun main() {
  val circle = Circle(5.0)
  println("The Circle is: ${circle.calculateArea()}")

  val square = Square(6.0)
  println("The Square is: ${square.calculateArea()}")
}