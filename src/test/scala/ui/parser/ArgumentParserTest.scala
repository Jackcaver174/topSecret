package ui.parser

import org.scalatest.funsuite.AnyFunSuite
import ui.arguments.Argument
import scala.collection.mutable.ListBuffer

class ArgumentParserTest extends AnyFunSuite {

  test("parseArgs correctly parses all known arguments in order") {
    val parser = new ArgumentParser()

    val args = Seq(
      "--image", "test.png",
      "--output-console",
      "--output-file", "out.txt",
      "--flip", "Y",
      "--scale", "2.0",
      "--font-aspect-ratio", "2:1",
      "--table", "bourke",
    )

    val parsed: ListBuffer[Argument] = parser.parseArgs(args)

    // Check that we got the correct number of arguments
    assert(parsed.length == 7)

    // Check types of parsed arguments (roughly, you can refine)
    assert(parsed(0).getClass.getSimpleName.contains("ImageArgument"))
    assert(parsed(1).getClass.getSimpleName.contains("OutputConsoleArgument"))
    assert(parsed(2).getClass.getSimpleName.contains("OutputFileArgument"))
    assert(parsed(3).getClass.getSimpleName.contains("FlipArgument"))
    assert(parsed(4).getClass.getSimpleName.contains("ScaleArgument"))
    assert(parsed(5).getClass.getSimpleName.contains("FontAspectRationArgument"))
    assert(parsed(6).getClass.getSimpleName.contains("TableArgument"))
  }

  test("parseArgs throws on unknown argument") {
    val parser = new ArgumentParser()
    val args = Seq("--unknown-arg")
    assertThrows[IllegalArgumentException] {
      parser.parseArgs(args)
    }
  }

  test("parseArgs handles empty arguments") {
    val parser = new ArgumentParser()
    val args = Seq.empty[String]
    val parsed = parser.parseArgs(args)
    assert(parsed.isEmpty)
  }

  test("parseArgs works with only one argument") {
    val parser = new ArgumentParser()
    val args = Seq("--output-console")
    val parsed = parser.parseArgs(args)
    assert(parsed.length == 1)
    assert(parsed.head.getClass.getSimpleName.contains("OutputConsoleArgument"))
  }
}
