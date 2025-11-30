package backend.services.filters

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.services.filters.ascii.FlipperFilter
import org.scalatest.funsuite.AnyFunSuite

class FlipperFilterTest extends AnyFunSuite {

  private val image = PixelImage[AsciiPixel](
    width = 3,
    height = 2,
    pixels = Array(
      Array(AsciiPixel('a'), AsciiPixel('b'), AsciiPixel('c')),
      Array(AsciiPixel('d'), AsciiPixel('e'), AsciiPixel('f'))
    )
  )

  test("flip vertical reverses columns in each row") {
    val filter = FlipperFilter(vertical = true)
    val flipped = filter.apply(image)

    val expected = Array(
      Array(AsciiPixel('c'), AsciiPixel('b'), AsciiPixel('a')),
      Array(AsciiPixel('f'), AsciiPixel('e'), AsciiPixel('d'))
    )

    assert(flipped.height == image.height)
    assert(flipped.width == image.width)

    for (y <- flipped.pixels.indices) {
      for (x <- flipped.pixels(y).indices) {
        assert(flipped.pixels(y)(x) == expected(y)(x),
          s"Pixel mismatch at ($y,$x): got ${flipped.pixels(y)(x)}, expected ${expected(y)(x)}")
      }
    }

  }

  test("flip horizontal reverses row order") {
    val filter = FlipperFilter(vertical = false, horizontal = true)
    val flipped = filter.apply(image)

    val expected = Array(
      Array(AsciiPixel('d'), AsciiPixel('e'), AsciiPixel('f')),
      Array(AsciiPixel('a'), AsciiPixel('b'), AsciiPixel('c'))
    )

    assert(flipped.height == image.height)
    assert(flipped.width == image.width)

    for (y <- flipped.pixels.indices) {
      for (x <- flipped.pixels(y).indices) {
        assert(flipped.pixels(y)(x) == expected(y)(x),
          s"Pixel mismatch at ($y,$x): got ${flipped.pixels(y)(x)}, expected ${expected(y)(x)}")
      }
    }
  }

  test("setVerticalAxis returns vertical filter") {
    val filter = FlipperFilter().setVerticalAxis()
    assert(filter.vertical)
    assert(!filter.horizontal)
  }

  test("setHorizontalAxis returns horizontal filter") {
    val filter = FlipperFilter().setHorizontalAxis()
    assert(!filter.vertical)
    assert(filter.horizontal)
  }

  test("require fails if both axes are the same") {
    assertThrows[IllegalArgumentException] {
      FlipperFilter(vertical = true, horizontal = true)
    }
    assertThrows[IllegalArgumentException] {
      FlipperFilter(vertical = false, horizontal = false)
    }
  }
}
