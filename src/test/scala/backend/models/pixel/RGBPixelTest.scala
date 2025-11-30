package backend.models.pixel

import org.scalatest.funsuite.AnyFunSuite

class RGBPixelTest extends AnyFunSuite {
  test("RGBPixel cannot be created with red, green, blue value > 255") {
    assertThrows[IllegalArgumentException] {
      val pixel = RGBPixel(256, 0, 0)
    }

    assertThrows[IllegalArgumentException] {
      val pixel = RGBPixel(0, 256, 0)
    }

    assertThrows[IllegalArgumentException] {
      val pixel = RGBPixel(0, 0, 256)
    }
  }

  test("RGBPixel cannot be created with red, green, blue value < 0") {
    assertThrows[IllegalArgumentException] {
      val pixel = RGBPixel(-1, 20, 12)
    }

    assertThrows[IllegalArgumentException] {
      val pixel = RGBPixel(20, -1, 12)
    }

    assertThrows[IllegalArgumentException] {
      val pixel = RGBPixel(20, 12, -1)
    }
  }

  test("RGBPixel will be created with normal values") {
    val pixel = RGBPixel(1, 1, 1)
  }
}
