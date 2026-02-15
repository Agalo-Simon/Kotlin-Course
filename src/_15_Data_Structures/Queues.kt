package _15_Data_Structures

fun main() {
  val queue = ArrayDeque<Int>()
  queue.add(1)
  queue.add(3)
  queue.add(4)
  queue.add(30)
  println(queue)
  println(queue.removeFirst())

}