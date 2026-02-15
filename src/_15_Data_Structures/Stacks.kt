package _15_Data_Structures

import java.util.Stack

fun main() {
  val stack = Stack<Int>()
  stack.push(1)
  stack.push(3)
  stack.push(4)
  stack.push(30)
  stack.push(100)
  stack.peek()
  println(stack)
  println(stack.pop())

}