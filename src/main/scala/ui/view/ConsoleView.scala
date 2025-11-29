package ui.view

import facades.ImageProcessingFacade
import ui.parser.ArgumentParser
import ui.validator.ArgumentValidator

class ConsoleView {
  def run(args: Seq[String]): Unit = {
    val arguments = new ArgumentParser().parseArgs(args)
    val config = new ArgumentValidator().run(arguments)
    new ImageProcessingFacade(config).process()
  }
}
