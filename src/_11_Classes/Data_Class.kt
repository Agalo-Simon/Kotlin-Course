package _11_Classes

//=========Data class==================//

data class Car(val name: String, val year:Int)

fun main() {

  val car = Car("Toyota", 2004)
  val car2 = Car("Honda", 2008)
  println(car)
  println(car.name)
  println(car === car2)

}