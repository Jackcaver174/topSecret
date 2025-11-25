package frontend.api

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.models.Config

import java.io.PrintWriter

object UIImageDumper {
  def dumpImage(image: PixelImage[AsciiPixel], config: Config): Unit = {
    val ascii: String =
      image.pixels
        .map(row => row.map(_.char).mkString)
        .mkString("\n")

    if (config.output_to_console) {
      print(ascii)
    }

    if (config.output != "") {
      new PrintWriter(config.output) { write(ascii); close() }
    }
  }
}
