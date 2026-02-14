package _11_Classes
/*
* Class: Is the blueprint for object.
* Object: Is an instance of a class.
* */

//=========Basic class==================//

class Employee(val  name: String, val age:Int, val gender: String) {
  fun greet(){
    println("Hello,my name is $name")
  }
  fun introduce(){
    println("I am $name, $age years old  and identify me as $gender")
  }
}


fun main() {
  val person = Employee("Galos", 20, "Male")
  person.greet()
  person.introduce()

}