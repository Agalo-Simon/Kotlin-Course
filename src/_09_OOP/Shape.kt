package _09_OOP

open class Shape {
  open fun draw(){
    println("Drawing a shape")
  }
}
class Circle: Shape(){
  override fun draw(){
    println("Drawing a Circle")
  }
}
class Square: Shape(){
  override fun draw(){
    println("Drawing a Square")
  }
}

fun main() {
  val shape = Shape()
  val circle = Circle()
  val  square = Square()

  shape.draw()
  circle.draw()
  square.draw()

}