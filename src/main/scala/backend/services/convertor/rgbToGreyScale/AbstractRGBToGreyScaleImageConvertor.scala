package backend.services.convertor.rgbToGreyScale

import backend.models.image.PixelImage
import backend.models.pixel.{GreyScalePixel, RGBPixel}
import backend.services.convertor.ImageConvertor

abstract class AbstractRGBToGreyScaleImageConvertor extends ImageConvertor[PixelImage[RGBPixel], PixelImage[GreyScalePixel]] {
  override def convert(image: PixelImage[RGBPixel]): PixelImage[GreyScalePixel]
}
