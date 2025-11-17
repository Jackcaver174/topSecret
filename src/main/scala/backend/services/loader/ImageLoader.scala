package backend.services.loader

import backend.models.Image

trait ImageLoader[Source] {
  def loadImage(source: Source): Image
}
