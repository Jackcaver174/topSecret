package backend.services.filters

import backend.models.AsciiImage

class ScaleFilter private (val factor: Double) extends Filter {

  require(factor > 0, "Scale factor must be positive")

  def withFactor(newFactor: Double): ScaleFilter = {
    require(newFactor > 0, "Scale factor must be positive")
    new ScaleFilter(newFactor)
  }

  override def apply(image: AsciiImage): AsciiImage = {
    val oldChars = image.characters
    val oldH = oldChars.length
    val oldW = oldChars.head.length

    val newH = (oldH * factor).toInt
    val newW = (oldW * factor).toInt

    val scaled =
      Vector.tabulate(newH, newW) { (y, x) =>
        val srcY = (y / factor).toInt
        val srcX = (x / factor).toInt
        oldChars(srcY)(srcX)
      }

    AsciiImage(width = newW, height = newH, characters = scaled)
  }
}

object ScaleFilter {
  def apply(factor: Double = 1.0): ScaleFilter = new ScaleFilter(factor)
}