package backend.models

case class Pixel(red: Int, green: Int, blue: Int) {
  def calculateGreyScale(): Double = {
    Math.min(0.3*red + 0.59*green + 0.11*blue, 255)
  }
}
