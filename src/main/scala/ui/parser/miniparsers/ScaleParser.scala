package ui.parser.miniparsers

import ui.arguments.{Argument, ScaleArgument}
import ui.parser.StringParser

class ScaleParser extends MiniParser {
  override def run(stringParser: StringParser): Argument = {
    ScaleArgument(stringParser.getArg)
  }
}
