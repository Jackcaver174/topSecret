package backend.models.pixel

case class GreyScalePixel(value: Int) extends Pixel {
  require(value >= 0 && value <= 255, s"Invalid value: $value")
}
