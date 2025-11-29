package backend.services.convertor.rgbToGreyScale

import backend.models.image.PixelImage
import backend.models.pixel.{GreyScalePixel, RGBPixel}

class StandardRGBToGreyScaleImageConvertor extends AbstractRGBToGreyScaleImageConvertor {
  override def convert(image: PixelImage[RGBPixel]): PixelImage[GreyScalePixel] = {
    val oldPixels = image.pixels
    val h = oldPixels.length
    val w = if (h == 0) 0 else oldPixels(0).length

    val greyPixels: Array[Array[GreyScalePixel]] =
      Array.tabulate(h, w) { (y, x) =>
        val p = oldPixels(y)(x)
        val greyVal = 0.3 * p.red + 0.59 * p.green + 0.11 * p.blue
        new GreyScalePixel(greyVal.toInt)
      }

    PixelImage[GreyScalePixel](w, h, greyPixels)
  }
}
