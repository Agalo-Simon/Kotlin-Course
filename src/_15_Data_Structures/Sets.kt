package _15_Data_Structures

fun main() {
  val setA = setOf(1, 2, 3, 4)
  val setB = setOf(3, 4, 5, 6)

  // Union: Everything in both sets
  println(setA union setB)      // [1, 2, 3, 4, 5, 6]

  // Intersect: Only what they have in common
  println(setA intersect setB)  // [3, 4]

  // Subtract: Elements in A that are NOT in B
  println(setA subtract setB)   // [1, 2]
  // Subtract: Elements in B that are NOT in A
  println(setB subtract setA)   // [5, 6]
}