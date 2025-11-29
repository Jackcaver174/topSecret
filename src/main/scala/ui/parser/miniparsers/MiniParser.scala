package ui.parser.miniparsers

import ui.arguments.Argument
import ui.parser.StringParser

trait MiniParser {
  def run(stringParser: StringParser): Argument
}
