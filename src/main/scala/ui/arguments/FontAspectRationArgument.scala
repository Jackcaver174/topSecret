package ui.arguments

import backend.models.ConfigBuilder
import backend.services.filters.ascii.FontAspectRatioFilter

class FontAspectRationArgument(xy: String) extends Argument {
  override def applyTo(builder: ConfigBuilder): Unit = {
    val parts = xy.split(':')
    if (parts.length != 2) {
      throw new IllegalArgumentException(s"Invalid format --font-aspect-ratio: $xy (expected X:Y)")
    }

    val x = parts(0).toIntOption.getOrElse(throw new IllegalArgumentException("X must be an integer"))
    val y = parts(1).toIntOption.getOrElse(throw new IllegalArgumentException("Y must be an integer"))
    builder.asciiFilters += FontAspectRatioFilter(x, y)
  }
} 

