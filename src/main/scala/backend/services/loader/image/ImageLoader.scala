package backend.services.loader.image

import backend.models.image.{AbstractImage, PixelImage}
import backend.models.pixel.RGBPixel
import backend.services.loader.Loader

trait ImageLoader extends Loader[PixelImage[RGBPixel]] {
  def load(): PixelImage[RGBPixel]
}
