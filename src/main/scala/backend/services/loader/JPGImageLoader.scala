package backend.services.loader

import backend.models.pixel.RGBPixel
import backend.models.image.PixelImage
import frontend.api.ConvertBufferedImageToRGBImage

import java.io.File
import javax.imageio.ImageIO

class JPGImageLoader extends FileImageLoader {

  override def loadImage(file: File): PixelImage[RGBPixel] = {
    val image = ImageIO.read(file)
    ConvertBufferedImageToRGBImage.convert(image)
  }
}
