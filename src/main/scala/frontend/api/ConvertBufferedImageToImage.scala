package frontend.api

import backend.models.{Image, Pixel}

import java.awt.image.BufferedImage

object ConvertBufferedImageToImage {
  def convert(buffered: BufferedImage): Image = {
    val height = buffered.getHeight
    val width = buffered.getWidth

    val pixels =
      Vector.tabulate(height, width) { (y, x) =>
        val rgb = buffered.getRGB(x, y)
        Pixel(
          (rgb >> 16) & 0xFF,
          (rgb >> 8) & 0xFF,
          rgb & 0xFF
        )
      }

    Image(width, height, pixels)
  }
}
