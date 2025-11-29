package backend.services.loader.image

import backend.models.image.PixelImage
import backend.models.pixel.RGBPixel

import java.io.File
import javax.imageio.ImageIO

class PNGImageLoader(file: File) extends FileImageLoader(file) {
  require(file.getPath.endsWith(".png"))
  override def load(): PixelImage[RGBPixel] = {
    val image = ImageIO.read(file)
    convertToRGBImage(image)
  }
}
