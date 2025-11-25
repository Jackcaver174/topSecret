package backend.models.image

import backend.models.pixel.Pixel

case class PixelImage[P <: Pixel](override val width: Int,
                                  override val height: Int,
                                  pixels: Array[Array[P]]) extends AbstractImage
