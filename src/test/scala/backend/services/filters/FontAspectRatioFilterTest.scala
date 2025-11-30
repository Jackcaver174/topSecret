package backend.services.filters

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.services.filters.ascii.FontAspectRatioFilter
import org.scalatest.funsuite.AnyFunSuite

class FontAspectRatioFilterTest extends AnyFunSuite {

  private val image = PixelImage[AsciiPixel](
    width = 2,
    height = 2,
    pixels = Array(
      Array(AsciiPixel('a'), AsciiPixel('b')),
      Array(AsciiPixel('c'), AsciiPixel('d'))
    )
  )

  test("withX updates x while keeping y") {
    val filter = FontAspectRatioFilter(1, 2)
    val newFilter = filter.withX(3)
    assert(newFilter.x == 3)
    assert(newFilter.y == 2)
  }

  test("withY updates y while keeping x") {
    val filter = FontAspectRatioFilter(3, 2)
    val newFilter = filter.withY(5)
    assert(newFilter.x == 3)
    assert(newFilter.y == 5)
  }

  test("apply with x = y returns same height") {
    val filter = FontAspectRatioFilter(1, 1)
    val result = filter.apply(image)

    assert(result.width == image.width)
    assert(result.height == image.height)

    for (y <- result.pixels.indices; x <- result.pixels(y).indices) {
      assert(result.pixels(y)(x).char == image.pixels(y)(x).char)
    }
  }

  test("apply scales height correctly with x > y") {
    val filter = FontAspectRatioFilter(2, 1)
    val result = filter.apply(image)

    val expectedHeight = math.max(1, (image.height * (2.0 / 1.0)).toInt)
    assert(result.height == expectedHeight)
    assert(result.width == image.width)

    for (newY <- 0 until result.height; x <- 0 until result.width) {
      val srcY = math.min((newY / 2.0).toInt, image.height - 1)
      assert(result.pixels(newY)(x).char == image.pixels(srcY)(x).char)
    }
  }

  test("apply scales height correctly with x < y") {
    val filter = FontAspectRatioFilter(1, 2)
    val result = filter.apply(image)

    val expectedHeight = math.max(1, (image.height * (1.0 / 2.0)).toInt)
    assert(result.height == expectedHeight)
    assert(result.width == image.width)

    for (newY <- 0 until result.height; x <- 0 until result.width) {
      val srcY = math.min((newY / 0.5).toInt, image.height - 1)
      assert(result.pixels(newY)(x).char == image.pixels(srcY)(x).char)
    }
  }

  test("apply throws if x or y <= 0") {
    assertThrows[IllegalArgumentException] {
      FontAspectRatioFilter(0, 1).apply(image)
    }
    assertThrows[IllegalArgumentException] {
      FontAspectRatioFilter(1, 0).apply(image)
    }
  }
}
