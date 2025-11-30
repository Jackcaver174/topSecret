package backend.models

import org.scalatest.funsuite.AnyFunSuite

class AxisTest extends AnyFunSuite {
  test("Axis should correctly recognise X as horizontal") {
    val axis = Axis("X")
    assert(axis.isHorizontal)
  }

  test("Axis should correctly recognise Y as vertical") {
    val axis = Axis("Y")
    assert(axis.isVertical)
  }

  test("Axis should correctly recognise x as horizontal") {
    val axis = Axis("x")
    assert(axis.isHorizontal)
  }

  test("Axis should correctly recognise y as vertical") {
    val axis = Axis("y")
    assert(axis.isVertical)
  }

  test("Axis cannot be created with other then X | Y") {
    assertThrows[IllegalArgumentException] {
      val axis = Axis("N")
    }
  }

  test("Axis cannot be vertical AND horizontal at the same time") {
    val axis = Axis("y")
    assert(axis.isVertical && ! axis.isHorizontal)
  }
}
