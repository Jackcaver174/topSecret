package backend.models.image

import backend.models.pixel.Pixel

case class PixelImage[P <: Pixel](width: Int,
                                  height: Int,
                                  pixels: Array[Array[P]]) extends AbstractImage {

  require(pixels.length == height && pixels.forall(_.length == width),
    "Pixel array dimensions must match width and height")

}
