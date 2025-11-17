package backend.services.filters

import backend.models.{AsciiImage, Image}

class FlipperFilter private (vertical: Boolean = true, horizontal: Boolean = false) extends Filter {
  
  require( (vertical && !horizontal) || (!vertical && horizontal) )

  def setVerticalAxis(): FlipperFilter = new FlipperFilter(true, false)
  def setHorizontalAxis(): FlipperFilter = new FlipperFilter(false, true)

  override def apply(image: AsciiImage): AsciiImage = {
    if (vertical) {
     return flipVertical(image)
    }

    flipHorizontal(image)
  }

  def flipVertical(image: AsciiImage): AsciiImage = {
    val flipped = image.characters.map(_.reverse)
    AsciiImage(image.width, image.height, flipped)
  }

  def flipHorizontal(image: AsciiImage): AsciiImage = {
    val flipped = image.characters.reverse
    image.copy(characters=flipped)
  }
}

object FlipperFilter {
  def apply(vertical: Boolean = true, horizontal: Boolean = false): FlipperFilter = new FlipperFilter(vertical, horizontal)
}