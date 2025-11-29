package ui.parser.miniparsers

import ui.arguments.{Argument, TableArgument}
import ui.parser.StringParser

class TableParser extends MiniParser {
  override def run(stringParser: StringParser): Argument = {
    TableArgument(stringParser.getArg)
  }
}
