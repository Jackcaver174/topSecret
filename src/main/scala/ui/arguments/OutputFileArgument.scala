package ui.arguments

import backend.models.ConfigBuilder
import backend.services.exporter.text.FileOutputExporter

import java.io.File

class OutputFileArgument(stringPath: String) extends Argument {
  override def applyTo(builder: ConfigBuilder): Unit = {
    val file = new File(stringPath)
    builder.exporters += FileOutputExporter(file)
  }
}
