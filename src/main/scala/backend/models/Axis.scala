package backend.models

case class Axis(value: String) {
  require(value.toLowerCase() == "x" || value.toLowerCase() == "y")
  def isHorizontal: Boolean = value.toLowerCase == "x"
  def isVertical: Boolean = value.toLowerCase == "y"
}
