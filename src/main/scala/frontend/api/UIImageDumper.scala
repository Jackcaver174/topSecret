package frontend.api

import backend.models.{AsciiImage, Config}

import java.io.PrintWriter

object UIImageDumper {
  def dumpImage(image: AsciiImage, config: Config): Unit = {
    val ascii: String = image.characters.map(_.mkString).mkString("\n")

    if (config.output_to_console) {
      print(ascii)
    }


    println(s"Output file: ${config.output}")
    if (config.output != "") {
      println("som tu")
      new PrintWriter(config.output) { write(ascii); close() }
    }
  }
}
