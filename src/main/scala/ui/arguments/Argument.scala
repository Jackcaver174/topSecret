package ui.arguments

import backend.models.ConfigBuilder

trait Argument {
  def applyTo(builder: ConfigBuilder): Unit
}
