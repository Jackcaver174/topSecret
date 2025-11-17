package backend.services.loader

import backend.models.Image
import frontend.api.ConvertBufferedImageToImage

import java.io.File
import javax.imageio.ImageIO

class BitmapImageLoader extends FileImageLoader {
  
  override def loadImage(file: File): Image = {
    val image = ImageIO.read(file)
    ConvertBufferedImageToImage.convert(image) 
  }
}
