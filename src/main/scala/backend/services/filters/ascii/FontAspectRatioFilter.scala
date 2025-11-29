package backend.services.filters.ascii

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.services.filters.Filter

case class FontAspectRatioFilter (x: Int = 1, y: Int = 1) extends AsciiFilter {

  def withX(loadedX: Int): FontAspectRatioFilter = FontAspectRatioFilter(loadedX, y)
  def withY(loadedY: Int): FontAspectRatioFilter = FontAspectRatioFilter(x, loadedY)

  override def apply(image: PixelImage[AsciiPixel]): PixelImage[AsciiPixel] = {
    require(x > 0 && y > 0, "Font aspect ratio must be positive")

    val oldPixels = image.pixels
    val oldH = oldPixels.length
    val oldW = if (oldH == 0) 0 else oldPixels(0).length

    val ratio = x.toDouble / y.toDouble
    val newH = math.max(1, (oldH * ratio).toInt)

    val newPixels: Array[Array[AsciiPixel]] =
      Array.tabulate(newH, oldW) { (newY, newX) =>
        val srcY = math.min((newY / ratio).toInt, oldH - 1)
        oldPixels(srcY)(newX)
      }

    PixelImage[AsciiPixel](width = oldW, height = newH, pixels = newPixels)
  }
}