package backend.models.pixel

import org.scalatest.funsuite.AnyFunSuite

class AsciiPixelTest extends AnyFunSuite {
  test("AsciiPixel will handle unusual ascii characters") {
    var pixel = AsciiPixel('`')
    assert(pixel.char == '`')

    pixel = AsciiPixel('′')
    assert(pixel.char == '′')

    pixel = AsciiPixel('$')
    assert(pixel.char == '$')

    pixel = AsciiPixel('^')
    assert(pixel.char == '^')

    pixel = AsciiPixel('~')
    assert(pixel.char == '~')

  }
}
