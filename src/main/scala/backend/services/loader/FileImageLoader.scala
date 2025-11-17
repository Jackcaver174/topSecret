package backend.services.loader

import backend.models.Image
import java.io.File

trait FileImageLoader extends ImageLoader[File] {
  def loadImage(file: File): Image
}
