package backend.services.loader.image

import backend.models.image.{AbstractImage, PixelImage}
import backend.models.pixel.RGBPixel
import backend.services.loader.image.ImageLoader

import java.awt.image.BufferedImage
import java.io.File

abstract class FileImageLoader(val file: File) extends ImageLoader {
  protected def convertToRGBImage(buffered: BufferedImage): PixelImage[RGBPixel] = {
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
