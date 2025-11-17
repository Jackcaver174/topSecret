package backend.services.filters

import backend.models.AsciiImage

class FontAspectRatioFilter private (x: Int = 1, y: Int = 1) extends Filter {

  def withX(loadedX: Int): FontAspectRatioFilter = new FontAspectRatioFilter(loadedX, y)
  def withY(loadedY: Int): FontAspectRatioFilter = new FontAspectRatioFilter(x, loadedY)

  override def apply(image: AsciiImage): AsciiImage = {
    require(x > 0 && y > 0, "Font aspect ratio must be positive")

    val oldChars = image.characters
    val oldH = oldChars.length
    val oldW = oldChars.head.length

    val ratio = x.toDouble / y.toDouble
    val newH = (oldH * ratio).toInt

    val corrected =
      Vector.tabulate(newH, oldW) { (newY, newX) =>
        val srcY = (newY / ratio).toInt
        oldChars(srcY)(newX)
      }

    AsciiImage(width = oldW, height = newH, characters = corrected)
  }}

object FontAspectRatioFilter {
  def apply(x: Int = 1, y: Int = 1): FontAspectRatioFilter = new FontAspectRatioFilter(x, y)
}