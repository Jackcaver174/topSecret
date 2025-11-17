package backend.services.ascii_converter

import backend.models.{AsciiImage, Image, Table}

object AsciiConverter {

  def convert(image: Image, table: Table): AsciiImage = {
    val chars: Vector[Vector[Char]] =
      Vector.tabulate(image.height, image.width) { (y, x) =>
        val pixel = image.pixels(y)(x)
        table.getCharacterFromGreyValue(pixel.calculateGreyScale())
      }

    AsciiImage(image.width, image.height, chars)
  }}
