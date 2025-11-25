package backend.services.loader

import backend.models.image.AbstractImage

trait ImageLoader[Source] {
  def loadImage(source: Source): AbstractImage
}
