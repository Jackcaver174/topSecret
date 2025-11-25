package backend.services.convertor

import backend.models.image.AbstractImage

trait Convertor[I <: AbstractImage, O <: AbstractImage] {
  def convert(image: I): O
}
