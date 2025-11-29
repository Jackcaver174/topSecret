package ui.arguments

import backend.models.ConfigBuilder
import backend.services.exporter.text.StdOutputExporter

class OutputConsoleArgument extends Argument {
  override def applyTo(builder: ConfigBuilder): Unit = {
    builder.exporters += StdOutputExporter()
  }
}
