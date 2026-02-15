package _12_Control_Structures


@Suppress("KotlinConstantConditions")
fun controlFlow(){
  val x =14
  if (x> 5){
    println("The value of x is greater than 5")
  }
  else{
    println("The value of x is less than 5")
  }
  println("=====For loop======")
  var count = 0
  for (count in 1..10){
    println("The value of i: $count ")
  }
  println("=====While======")
  while (count <= 5){
    println("While Count: $count")
    count++
  }
  println("=====Do-while======")
  do {
    println("Do Count = $count")
    count++
  }while (count < 10)

  println("=====When Statement=====")
  val day =4
  when(day){
    1 -> println("Today is Monday")
    2 -> println("Today is Tuesday")
    3 -> println("Today is Wednesday")
    4 -> println("Today is Thursday")
    5 -> println("Today is Friday")
    6 -> println("Today is Saturday")
    7 -> println("Today is Sunday")
    else -> println("The select day is invalid!.")
  }
}


fun main() {
   controlFlow()
}
