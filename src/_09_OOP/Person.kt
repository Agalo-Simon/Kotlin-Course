package _09_OOP

class Person {
  var name: String=""
  var age: Int =0

  fun speak(){
    println("Hello my name is $name and I am $age years old.")
  }
}

fun main(){
  val person = Person()
  person.name = "Agalo Simon"
  person.age = 30
  person.speak()
}
