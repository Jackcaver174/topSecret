package ui.parser.miniparsers

import backend.models.Axis
import ui.arguments.{Argument, FlipArgument}
import ui.parser.StringParser

class FlipParser extends MiniParser {
  override def run(stringParser: StringParser): Argument = {
    FlipArgument(Axis(stringParser.getArg))
  }
}
