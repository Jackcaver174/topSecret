package backend.models.image

import backend.models.pixel.Pixel

case class PixelImage[P <: Pixel](width: Int,
                                  height: Int,
                                  pixels: Array[Array[P]]) extends AbstractImage
