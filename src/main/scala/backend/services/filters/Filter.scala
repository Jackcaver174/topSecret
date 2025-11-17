package backend.services.filters

import backend.models.AsciiImage

trait Filter {
  def apply(image: AsciiImage): AsciiImage
}
