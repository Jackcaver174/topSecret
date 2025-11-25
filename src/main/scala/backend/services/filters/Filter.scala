package backend.services.filters

import backend.models.image.{AbstractImage, PixelImage}
import backend.models.pixel.AsciiPixel

trait Filter[I] {
  def apply(image: I): I
}
