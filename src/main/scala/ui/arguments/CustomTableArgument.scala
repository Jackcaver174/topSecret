package ui.arguments

import backend.models.ConfigBuilder
import backend.models.table.linear.CustomLinearTable
import backend.services.convertor.greyScaleToAscii.GreyScaleToAsciiImageConvertor

class CustomTableArgument(characters: String) extends Argument {
  override def applyTo(builder: ConfigBuilder): Unit = {
    builder.greyScaleToAsciiConvertor = new GreyScaleToAsciiImageConvertor(CustomLinearTable(characters))
  }
}
