package backend.models.pixel

import org.scalatest.funsuite.AnyFunSuite

class GreyScalePixelTest extends AnyFunSuite {
  test("GreyScalePixel's value must be between 0 and 255") {
    assertThrows[IllegalArgumentException] {
      val pixel = GreyScalePixel(-1)
    }

    assertThrows[IllegalArgumentException] {
      val pixel = GreyScalePixel(256)
    }

    val pixel = GreyScalePixel(1)
  }
}