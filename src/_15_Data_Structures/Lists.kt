package _15_Data_Structures

fun main() {
  val names = listOf("Agalo", "James", "Alice","Mary")
  for (name in names){
  println(name)
  }
  println(names)

  val numbers = mutableListOf(1,2,3,4)
  numbers.add(10) // add element to the end
  numbers[2]= 20 // update the element at index 2.
  numbers.removeAt(4) //remove element at index 4
  println(numbers)
}