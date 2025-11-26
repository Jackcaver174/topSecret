package frontend.api

import backend.models.image.PixelImage
import backend.models.pixel.RGBPixel

import java.awt.image.BufferedImage

object ConvertBufferedImageToRGBImage {
  def convert(buffered: BufferedImage): PixelImage[RGBPixel] = {
    val height = buffered.getHeight
    val width = buffered.getWidth

    val pixels =
      Array.tabulate(height, width) { (y, x) =>
        val rgb = buffered.getRGB(x, y)
        RGBPixel(
          (rgb >> 16) & 0xFF,
          (rgb >> 8) & 0xFF,
          rgb & 0xFF
        )
      }

    PixelImage[RGBPixel](width, height, pixels)
  }
}
