package ui.arguments

import backend.models.{Axis, ConfigBuilder}
import backend.services.filters.ascii.FlipperFilter

class FlipArgument(axis: Axis) extends Argument {
  override def applyTo(builder: ConfigBuilder): Unit = {
    if (axis.isHorizontal) {
      builder.asciiFilters += FlipperFilter(false, true)
    } else if (axis.isVertical) {
      builder.asciiFilters += FlipperFilter(true, false)
    } else {
      throw new IllegalArgumentException("Invalid axis for flipper filter")
    }
  }
}
