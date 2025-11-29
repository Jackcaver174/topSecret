package ui.arguments

import backend.models.ConfigBuilder
import backend.services.filters.ascii.ScaleFilter

class ScaleArgument(stringFactor: String) extends Argument {
  override def applyTo(builder: ConfigBuilder): Unit = {
    val factor: Double = stringFactor.toDoubleOption.getOrElse(
      throw new IllegalArgumentException(s"Factor for scale filter must be double, \"$stringFactor\" given")
    )
    builder.asciiFilters += ScaleFilter(factor)
  }
}
