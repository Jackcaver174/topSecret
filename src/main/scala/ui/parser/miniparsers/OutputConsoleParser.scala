package ui.parser.miniparsers

import ui.arguments.{Argument, OutputConsoleArgument}
import ui.parser.StringParser

class OutputConsoleParser extends MiniParser {
  override def run(stringParser: StringParser): Argument = {
    OutputConsoleArgument()
  }
}
