package _09_OOP
/*
* Object-Oriented Programming (OOP): Is programming paradigm that revolves
* around the concept of objects.
* */
class Account {
   private var balance:Double= 0.0

  fun deposit(amount: Double){
    if (amount > 0){
      balance += amount
    }
  }
  fun withdraw(amount: Double){
    if (amount > 0 && amount <= balance){
      balance -=amount
    }
  }
  fun getBalance(): Double{
    return balance
  }
}

fun main() {
  val account = Account()
  account.deposit(12000.0)
  account.withdraw(3000.0)
  println("Balance : ${account.getBalance()} ssp")
}