object Yapper {

  val greeting:String=""
  val farewell:String=""
  def main(args: Array[String]): Unit = {
    println("Hello my fellow memeros")
  }

  def say(something:String):Unit={

  }

  @main def helloInteractive(): Unit =
    println("Please enter ur name fuckass: ")
    val name = scala.io.StdIn.readLine()
    println(s"Hello, $name!")
}