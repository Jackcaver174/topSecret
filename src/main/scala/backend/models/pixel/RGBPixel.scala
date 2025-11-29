package backend.models.pixel

case class RGBPixel(red: Int, green: Int, blue: Int) extends Pixel {
  require(red >= 0 && red <= 255, s"Invalid red: $red")
  require(green >= 0 && green <= 255, s"Invalid green: $green")
  require(blue >= 0 && blue <= 255, s"Invalid blue: $blue")
}
