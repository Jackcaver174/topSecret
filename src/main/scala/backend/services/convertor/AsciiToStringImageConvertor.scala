package backend.services.convertor

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel

class AsciiToStringImageConvertor extends ImageConvertor[PixelImage[AsciiPixel], String] {
  override def convert(image: PixelImage[AsciiPixel]): String = {
    image.pixels
      .map(row => row.map(_.char).mkString)
      .mkString("\n")
  } 
}
