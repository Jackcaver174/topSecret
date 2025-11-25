package backend.services.filters.ascii

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.services.filters.Filter

class FlipperFilter private (vertical: Boolean = true, horizontal: Boolean = false) extends Filter[PixelImage[AsciiPixel]] {
  
  require( (vertical && !horizontal) || (!vertical && horizontal) )

  def setVerticalAxis(): FlipperFilter = new FlipperFilter(true, false)
  def setHorizontalAxis(): FlipperFilter = new FlipperFilter(false, true)

  override def apply(image: PixelImage[AsciiPixel]): PixelImage[AsciiPixel] = {
    if (vertical) {
     return flipVertical(image)
    }

    flipHorizontal(image)
  }

  private def flipVertical(image: PixelImage[AsciiPixel]): PixelImage[AsciiPixel] = {
    val flipped = image.pixels.map(_.reverse)
    PixelImage[AsciiPixel](image.width, image.height, flipped)
  }

  private def flipHorizontal(image: PixelImage[AsciiPixel]): PixelImage[AsciiPixel] = {
    val flipped = image.pixels.reverse
    image.copy(pixels=flipped)
  }
}

object FlipperFilter {
  def apply(vertical: Boolean = true, horizontal: Boolean = false): FlipperFilter = new FlipperFilter(vertical, horizontal)
}