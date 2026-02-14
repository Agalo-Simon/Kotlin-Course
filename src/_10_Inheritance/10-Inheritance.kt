package _10_Inheritance
/*
Inheritance: Is a fundamental concept in Object-Oriented Programming
that allowed one class to inherit the properties and behaviors of another class.
*/

open class Person {
  open var name: String = ""
  open fun greet(){
    println("Hello $name")
  }

}
class Student: Person(){
  override var name: String = ""
  override fun greet(){
    println("Goodbye! $name")
  }

}
// Class inheritance.Animal
open class Animal{
  fun speak(){
    println("inheritance.Animal is speaking")
  }

}
// class inheritance.Dog inherit the properties of inheritance.Animal
class Dog: Animal(){
  fun bark(){
    println("Woof! Woof!")
  }
}

fun main() {
  val student = Student()
  student.name = "Agalo Simon"
  student.greet()

  //=================
  val dog = Dog()
  dog.speak()
  dog.bark()
}

