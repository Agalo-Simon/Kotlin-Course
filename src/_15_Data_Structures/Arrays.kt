package _15_Data_Structures

fun array(){
  val numbers = arrayOf(1, 2,4,5,6,8,12)
  println(numbers.joinToString())
  println(numbers.contentToString())
  println(numbers[0])
}
fun main() {
  array()
}