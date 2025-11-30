package backend.services.convertor

import org.scalatest.funsuite.AnyFunSuite
import backend.models.image.PixelImage
import backend.models.pixel.{GreyScalePixel, RGBPixel}
import backend.services.convertor.rgbToGreyScale.StandardRGBToGreyScaleImageConvertor

class StandardRGBToGreyScaleImageConvertorTest extends AnyFunSuite {

  private val conv = new StandardRGBToGreyScaleImageConvertor()

  test("convert should correctly compute grayscale values") {
    val pixels = Array(
      Array(RGBPixel(100, 100, 100)),  // uniform -> grayscale = 100
      Array(RGBPixel(255, 0, 0))       // red -> 0.3 * 255 = 76.5 -> 76
    )

    val img = PixelImage(1, 2, pixels)
    val grey = conv.convert(img)

    assert(grey.width == 1)
    assert(grey.height == 2)

    assert(grey.pixels(0)(0).value == 100)
    assert(grey.pixels(1)(0).value == 76)
  }

  test("convert should produce identical dimensions") {
    val pixels = Array.fill(4, 6)(RGBPixel(10, 20, 30))
    val img = PixelImage(6, 4, pixels)

    val grey = conv.convert(img)

    assert(grey.width == 6)
    assert(grey.height == 4)
    assert(grey.pixels.length == 4)
    assert(grey.pixels.forall(_.length == 6))
  }

  test("convert should handle empty image") {
    val img = PixelImage[RGBPixel](0, 0, Array.empty)
    val grey = conv.convert(img)

    assert(grey.width == 0)
    assert(grey.height == 0)
    assert(grey.pixels.isEmpty)
  }

  test("convert should apply formula: 0.3R + 0.59G + 0.11B") {
    val px = RGBPixel(10, 200, 30)
    val pixels = Array(Array(px))
    val img = PixelImage(1, 1, pixels)

    val grey = conv.convert(img)
    val expected = (0.3 * 10 + 0.59 * 200 + 0.11 * 30).toInt

    assert(grey.pixels(0)(0).value == expected)
  }

  test("convert should handle multi-column multi-row image") {
    val pixels = Array(
      Array(RGBPixel(0, 0, 0), RGBPixel(255, 255, 255)),
      Array(RGBPixel(30, 60, 90), RGBPixel(10, 20, 30))
    )

    val img = PixelImage(2, 2, pixels)
    val grey = conv.convert(img)

    // 0,0 → black
    assert(grey.pixels(0)(0).value == 0)

    // 0,1 → white: 255
    assert(grey.pixels(0)(1).value == 255)

    // 1,0 → mixed
    val expected1 = (0.3 * 30 + 0.59 * 60 + 0.11 * 90).toInt
    assert(grey.pixels(1)(0).value == expected1)

    // 1,1 → mixed
    val expected2 = (0.3 * 10 + 0.59 * 20 + 0.11 * 30).toInt
    assert(grey.pixels(1)(1).value == expected2)
  }
}
