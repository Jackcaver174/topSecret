package backend.models.pixel

class GreyScalePixel(val value: Int) extends Pixel {
  require(value >= 0 && value <= 255, s"Invalid value: $value")
}
