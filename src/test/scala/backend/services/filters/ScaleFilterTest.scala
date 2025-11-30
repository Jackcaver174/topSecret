package backend.services.filters

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.services.filters.ascii.ScaleFilter
import org.scalatest.funsuite.AnyFunSuite

class ScaleFilterTest extends AnyFunSuite {

  private val image = PixelImage[AsciiPixel](
    width = 2,
    height = 2,
    pixels = Array(
      Array(AsciiPixel('a'), AsciiPixel('b')),
      Array(AsciiPixel('c'), AsciiPixel('d'))
    )
  )

  test("ScaleFilter with factor 1 should return identical image") {
    val filter = ScaleFilter(1)
    val result = filter.apply(image)

    assert(result.width == image.width)
    assert(result.height == image.height)

    for (y <- result.pixels.indices; x <- result.pixels(y).indices) {
      assert(result.pixels(y)(x).char == image.pixels(y)(x).char)
    }
  }

  test("ScaleFilter with factor > 1 should enlarge image") {
    val filter = ScaleFilter(2)
    val result = filter.apply(image)

    assert(result.width == 4)
    assert(result.height == 4)

    // Each original pixel should appear in 2x2 block
    assert(result.pixels(0)(0).char == 'a')
    assert(result.pixels(0)(1).char == 'a')
    assert(result.pixels(1)(0).char == 'a')
    assert(result.pixels(1)(1).char == 'a')

    assert(result.pixels(0)(2).char == 'b')
    assert(result.pixels(1)(2).char == 'b')
    assert(result.pixels(0)(3).char == 'b')
    assert(result.pixels(1)(3).char == 'b')

    assert(result.pixels(2)(0).char == 'c')
    assert(result.pixels(2)(1).char == 'c')
    assert(result.pixels(3)(0).char == 'c')
    assert(result.pixels(3)(1).char == 'c')

    assert(result.pixels(2)(2).char == 'd')
    assert(result.pixels(2)(3).char == 'd')
    assert(result.pixels(3)(2).char == 'd')
    assert(result.pixels(3)(3).char == 'd')
  }

  test("ScaleFilter with factor < 1 should shrink image") {
    val filter = ScaleFilter(0.5)
    val result = filter.apply(image)

    assert(result.width == 1)
    assert(result.height == 1)
    assert(result.pixels(0)(0).char == 'a')
  }

  test("ScaleFilter with invalid factor should throw") {
    assertThrows[IllegalArgumentException] {
      ScaleFilter(0)
    }
    assertThrows[IllegalArgumentException] {
      ScaleFilter(-1)
    }
  }

  test("withFactor creates new ScaleFilter with specified factor") {
    val filter = ScaleFilter(1)
    val newFilter = filter.withFactor(3)
    assert(newFilter.factor == 3)
  }
}
