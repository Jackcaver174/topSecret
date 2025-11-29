package ui.arguments

import backend.models.ConfigBuilder
import backend.models.table.Table
import backend.models.table.linear.BourkeTable
import backend.services.convertor.greyScaleToAscii.GreyScaleToAsciiImageConvertor

class TableArgument(name: String) extends Argument {
  override def applyTo(builder: ConfigBuilder): Unit = {
    val table: Table = name match {
      case "bourke" => BourkeTable()
      case _ => throw new IllegalArgumentException(s"Unknown table: $name")
    }

    builder.greyScaleToAsciiConvertor = new GreyScaleToAsciiImageConvertor(table)
  }
}
