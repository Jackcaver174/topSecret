package backend.services.filters.ascii

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.services.filters.Filter

class ScaleFilter private (val factor: Double) extends Filter[PixelImage[AsciiPixel]] {

  require(factor > 0, "Scale factor must be positive")

  def withFactor(newFactor: Double): ScaleFilter = {
    require(newFactor > 0, "Scale factor must be positive")
    new ScaleFilter(newFactor)
  }

  override def apply(image: PixelImage[AsciiPixel]): PixelImage[AsciiPixel] = {
    val oldPixels = image.pixels
    val oldH = oldPixels.length
    val oldW = if (oldH == 0) 0 else oldPixels(0).length

    val newH = math.max(1, (oldH * factor).toInt)
    val newW = math.max(1, (oldW * factor).toInt)

    val scaled: Array[Array[AsciiPixel]] =
      Array.tabulate(newH, newW) { (y, x) =>
        val srcY = math.min((y / factor).toInt, oldH - 1)
        val srcX = math.min((x / factor).toInt, oldW - 1)
        oldPixels(srcY)(srcX)
      }

    PixelImage[AsciiPixel](width = newW, height = newH, pixels = scaled)
  }
}

object ScaleFilter {
  def apply(factor: Double = 1.0): ScaleFilter = new ScaleFilter(factor)
}