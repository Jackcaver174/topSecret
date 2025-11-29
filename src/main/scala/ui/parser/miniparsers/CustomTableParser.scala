package ui.parser.miniparsers

import ui.arguments.{Argument, CustomTableArgument}
import ui.parser.StringParser

class CustomTableParser extends MiniParser {
  override def run(stringParser: StringParser): Argument = {
    CustomTableArgument(stringParser.getArg)
  }
}
