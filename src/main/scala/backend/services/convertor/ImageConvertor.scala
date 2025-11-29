package backend.services.convertor

import backend.models.image.AbstractImage

trait ImageConvertor[I <: AbstractImage, O] extends Convertor[I, O] {
  def convert(image: I): O
}
