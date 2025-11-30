package backend.models.table

import backend.models.table.nonlinear.CustomNonLinearTable
import org.scalatest.funsuite.AnyFunSuite

class CustomNonLinearTableTest extends AnyFunSuite {
  test("NonLinear simple test for correctness") {
    val table = CustomNonLinearTable(Map(
      'a' -> 200,
      'b' -> 200
    ))

    val result = (0 to 255).map(table.toChar)

    assert(result.take(128).forall(_ == 'a'))
    assert(result.slice(128, 256).forall(_ == 'b'))
  }

  test("NonLinear hard test for correctness") {
    val table = CustomNonLinearTable(Map(
      'a' -> 1,
      'b' -> 200,
      'c' -> 55,
      'd' -> 0,
      'e' -> 0
    ))

    val result = (0 to 255).map(table.toChar)

    assert(result.take(1).forall(_ == 'a'))
    assert(result.slice(1, 201).forall(_ == 'b'))
    assert(result.slice(201, 256).forall(_ == 'c'))
  }

  test("NonLinear table should throw when indexing outside bounds") {
    val table = CustomNonLinearTable(Map(
      'a' -> 200,
    ))
    assertThrows[IllegalArgumentException] {
      val char = table.toChar(-1)
    }

    assertThrows[IllegalArgumentException] {
      val char = table.toChar(256)
    }
  }
}
