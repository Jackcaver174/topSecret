package ui.parser.miniparsers

import ui.arguments.{Argument, FontAspectRationArgument}
import ui.parser.StringParser

class FontAspectRatioParser extends MiniParser {
  override def run(stringParser: StringParser): Argument = {
    FontAspectRationArgument(stringParser.getArg)
  }
}
