package backend.services.convertor

import org.scalatest.funsuite.AnyFunSuite
import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel

class AsciiToStringImageConvertorTest extends AnyFunSuite {

  test("convert should produce correct string for 2x3 image") {
    val pixels = Array(
      Array(AsciiPixel('a'), AsciiPixel('b'), AsciiPixel('c')),
      Array(AsciiPixel('d'), AsciiPixel('e'), AsciiPixel('f'))
    )
    val image = PixelImage(3, 2, pixels)
    val converter = new AsciiToStringImageConvertor

    val result = converter.convert(image)
    val expected =
      """abc
        |def""".stripMargin

    assert(result == expected)
  }

  test("convert should handle single-pixel image") {
    val image = PixelImage(1, 1, Array(Array(AsciiPixel('x'))))
    val converter = new AsciiToStringImageConvertor

    val result = converter.convert(image)
    assert(result == "x")
  }

  test("convert should handle empty image") {
    val image = PixelImage[AsciiPixel](0, 0, Array.empty)
    val converter = new AsciiToStringImageConvertor

    val result = converter.convert(image)
    assert(result.isEmpty)
  }

  test("convert should handle multiple rows with different lengths") {
    val pixels = Array(
      Array(AsciiPixel('1'), AsciiPixel('2')),
      Array(AsciiPixel('3'), AsciiPixel('4'))
    )
    val image = PixelImage(2, 2, pixels)
    val converter = new AsciiToStringImageConvertor

    val result = converter.convert(image)
    val expected =
      """12
        |34""".stripMargin

    assert(result == expected)
  }
}
