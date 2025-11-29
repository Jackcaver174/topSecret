package ui.parser.miniparsers

import ui.arguments.{Argument, ImageArgument}
import ui.parser.StringParser

class ImageParser extends MiniParser {
  override def run(stringParser: StringParser): Argument = {
    ImageArgument(stringParser.getArg)
  }
}
