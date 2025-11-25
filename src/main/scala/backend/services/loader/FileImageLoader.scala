package backend.services.loader

import backend.models.image.AbstractImage

import java.io.File

trait FileImageLoader extends ImageLoader[File] {
  def loadImage(file: File): AbstractImage
}
