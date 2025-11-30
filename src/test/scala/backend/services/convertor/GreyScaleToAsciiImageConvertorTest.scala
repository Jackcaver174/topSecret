package backend.services.convertor

import org.scalatest.funsuite.AnyFunSuite
import backend.models.image.PixelImage
import backend.models.pixel.{AsciiPixel, GreyScalePixel}
import backend.models.table.linear.BourkeTable
import backend.services.convertor.greyScaleToAscii.GreyScaleToAsciiImageConvertor

class GreyScaleToAsciiImageConvertorTest extends AnyFunSuite {

  private val table = new BourkeTable
  private val conv = new GreyScaleToAsciiImageConvertor(table)

  test("convert should correctly map grayscale pixels using BourkeTable") {
    val pixels = Array(
      Array(GreyScalePixel(0), GreyScalePixel(128), GreyScalePixel(255))
    )

    val img = PixelImage(3, 1, pixels)
    val ascii = conv.convert(img)

    val chars = table.characters

    val expected0 = chars(0)
    val bucketSize = 256 / chars.length
    val expected128 = chars(128 / bucketSize)
    val expected255 = chars.last

    assert(ascii.pixels(0)(0).char == expected0)
    assert(ascii.pixels(0)(1).char == expected128)
    assert(ascii.pixels(0)(2).char == expected255)
  }

  test("convert should preserve image dimensions") {
    val pixels = Array.fill(4, 6)(GreyScalePixel(100))
    val img = PixelImage(6, 4, pixels)

    val ascii = conv.convert(img)

    assert(ascii.width == 6)
    assert(ascii.height == 4)
    assert(ascii.pixels.length == 4)
    assert(ascii.pixels.forall(_.length == 6))
  }

  test("convert should handle empty image") {
    val img = PixelImage[GreyScalePixel](0, 0, Array.empty)
    val ascii = conv.convert(img)

    assert(ascii.width == 0)
    assert(ascii.height == 0)
    assert(ascii.pixels.isEmpty)
  }

  test("convert should apply BourkeTable mapping consistently") {
    val pixels = Array(
      Array(GreyScalePixel(10), GreyScalePixel(50), GreyScalePixel(200))
    )
    val img = PixelImage(3, 1, pixels)
    val ascii = conv.convert(img)

    val chars = table.characters
    val bucketSize = 256 / chars.length
    def expected(g: Int): Char = chars(g / bucketSize)

    assert(ascii.pixels(0)(0).char == expected(10))
    assert(ascii.pixels(0)(1).char == expected(50))
    assert(ascii.pixels(0)(2).char == expected(200))
  }
}
