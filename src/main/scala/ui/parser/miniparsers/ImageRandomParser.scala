package ui.parser.miniparsers

import ui.arguments.{Argument, ImageRandomArgument}
import ui.parser.StringParser

class ImageRandomParser extends MiniParser {
  override def run(stringParser: StringParser): Argument = {
    ImageRandomArgument()
  }
}
