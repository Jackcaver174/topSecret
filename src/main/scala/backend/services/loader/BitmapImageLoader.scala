package backend.services.loader

import backend.models.image.PixelImage
import backend.models.pixel.RGBPixel
import frontend.api.ConvertBufferedImageToImage

import java.io.File
import javax.imageio.ImageIO

class BitmapImageLoader extends FileImageLoader {

  override def loadImage(file: File): PixelImage[RGBPixel] = {
    val image = ImageIO.read(file)
    ConvertBufferedImageToImage.convert(image)
  }
}
