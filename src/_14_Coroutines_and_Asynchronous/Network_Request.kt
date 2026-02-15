package _14_Coroutines_and_Asynchronous

import kotlinx.coroutines.* // Essential for runBlocking, withContext, and Dispatchers
import java.net.URL

fun main() = runBlocking {
  val data = fetchData()
  println("Data: $data")
}

suspend fun fetchData(): String = withContext(Dispatchers.IO) {
  val url = URL("https://jsonplaceholder.typicode.com/posts/2")
  val connection = url.openConnection()
  val response = connection.getInputStream().bufferedReader().use { it.readText() }
  response
}