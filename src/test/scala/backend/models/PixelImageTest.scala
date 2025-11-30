package backend.models

import backend.models.image.PixelImage
import org.scalatest.funsuite.AnyFunSuite
import backend.models.pixel.GreyScalePixel

class PixelImageTest extends AnyFunSuite {

  test("PixelImage should store dimensions correctly") {
    val width = 10
    val height = 5
    val pixels = Array.fill(height, width)(GreyScalePixel(0))
    val img = PixelImage(width, height, pixels)

    assert(img.width == width)
    assert(img.height == height)
    assert(img.pixels.length == height)
    assert(img.pixels.forall(_.length == width))
  }

  test("PixelImage should store pixels correctly") {
    val width = 3
    val height = 2
    val pixels = Array(
      Array(GreyScalePixel(1), GreyScalePixel(2), GreyScalePixel(3)),
      Array(GreyScalePixel(4), GreyScalePixel(5), GreyScalePixel(6))
    )
    val img = PixelImage(width, height, pixels)

    for (y <- 0 until height; x <- 0 until width) {
      assert(img.pixels(y)(x) == pixels(y)(x), s"Pixel mismatch at ($x,$y)")
    }
  }

  test("PixelImage should allow empty image (0x0)") {
    val img = PixelImage[GreyScalePixel](0, 0, Array.empty)
    assert(img.width == 0)
    assert(img.height == 0)
    assert(img.pixels.isEmpty)
  }

  test("PixelImage should throw if pixel array dimensions do not match width/height") {
    val pixels = Array(
      Array(GreyScalePixel(1), GreyScalePixel(2)),
      Array(GreyScalePixel(3))
    )

    val ex = intercept[IllegalArgumentException] {
      PixelImage(2, 2, pixels)
    }
    assert(ex.getMessage.nonEmpty)
  }

  test("PixelImage should handle single-pixel image") {
    val img = PixelImage(1, 1, Array(Array(GreyScalePixel(42))))
    assert(img.width == 1)
    assert(img.height == 1)
    assert(img.pixels(0)(0).value == 42)
  }
}
