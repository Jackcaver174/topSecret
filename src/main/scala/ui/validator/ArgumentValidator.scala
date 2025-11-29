package ui.validator

import backend.models.{Config, ConfigBuilder}
import ui.arguments.Argument

import scala.collection.mutable.ListBuffer

class ArgumentValidator {
  def run(arguments: ListBuffer[Argument]): Config = {
    val builder = new ConfigBuilder()
    
    arguments.foreach(_.applyTo(builder))
    
    builder.build()
  }
}
