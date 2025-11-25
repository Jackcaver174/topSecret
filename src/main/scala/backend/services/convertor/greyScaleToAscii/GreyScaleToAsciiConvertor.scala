package backend.services.convertor.greyScaleToAscii

import backend.models.image.{AbstractImage, PixelImage}
import backend.models.pixel.{AsciiPixel, GreyScalePixel}
import backend.services.convertor.Convertor
import backend.models.Table

class GreyScaleToAsciiConvertor(val table: Table) extends Convertor[PixelImage[GreyScalePixel], PixelImage[AsciiPixel]] {
  override def convert(image: PixelImage[GreyScalePixel]): PixelImage[AsciiPixel] = {
    val old = image.pixels
    val h = old.length
    val w = if (h == 0) 0 else old(0).length

    val asciiPixels: Array[Array[AsciiPixel]] =
      Array.tabulate(h, w) { (y, x) =>
        val grey = old(y)(x).value
        val ch = table.getCharacterFromGreyValue(grey)
        new AsciiPixel(ch)
      }

    PixelImage[AsciiPixel](w, h, asciiPixels)
  }
}
