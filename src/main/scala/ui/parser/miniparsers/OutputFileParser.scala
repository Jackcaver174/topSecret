package ui.parser.miniparsers

import ui.arguments.{Argument, OutputFileArgument}
import ui.parser.StringParser

class OutputFileParser extends MiniParser {
  override def run(stringParser: StringParser): Argument = {
    OutputFileArgument(stringParser.getArg)
  }
}
