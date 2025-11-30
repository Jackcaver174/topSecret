package ui.parser

import org.scalatest.funsuite.AnyFunSuite

class StringParserTest extends AnyFunSuite {

  test("empty should return true for no arguments") {
    val parser = new StringParser(Seq())
    assert(parser.empty)
  }

  test("empty should return false when arguments exist") {
    val parser = new StringParser(Seq("a", "b"))
    assert(!parser.empty)
  }

  test("getArg should return arguments in order") {
    val parser = new StringParser(Seq("one", "two", "three"))

    assert(parser.getArg == "one")
    assert(!parser.empty)

    assert(parser.getArg == "two")
    assert(!parser.empty)

    assert(parser.getArg == "three")
    assert(parser.empty)
  }

  test("getArg should throw when no arguments left") {
    val parser = new StringParser(Seq("only"))
    assert(parser.getArg == "only")
    assert(parser.empty)
    assertThrows[IllegalAccessException] {
      parser.getArg
    }
  }
}
