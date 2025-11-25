package backend.services.convertor.rgbToGreyScale

import backend.models.image.PixelImage
import backend.models.pixel.{GreyScalePixel, RGBPixel}
import backend.services.convertor.Convertor

abstract class AbstractRGBToGreyScaleConvertor extends Convertor[PixelImage[RGBPixel], PixelImage[GreyScalePixel]] {
  override def convert(image: PixelImage[RGBPixel]): PixelImage[GreyScalePixel]
}
