package _11_Classes

sealed class Result{
  class Success(val message: String): Result()
  class Failure(val error: String): Result()
}
fun processResult(result: Result){
  when(result){
    is Result.Success -> println("Success ${result.message}")
    is Result.Failure -> println("Failure ${result.error}")
  }
}
fun main() {
  val result1 = Result.Success("Operation successfully!")
  val result2 = Result.Failure("Operation failed!.")

  processResult(result1)
  processResult(result2)
}
