package backend.services.loader.image

import backend.models.image.PixelImage
import backend.models.pixel.RGBPixel
import backend.services.loader.image.FileImageLoader

import java.io.File
import javax.imageio.ImageIO

class BitmapImageLoader(file: File) extends FileImageLoader(file) {
  require(file.getPath.endsWith(".bmp"))
  override def load(): PixelImage[RGBPixel] = {
    val image = ImageIO.read(file)
    convertToRGBImage(image)
  }
}
