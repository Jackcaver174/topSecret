package backend.models.table

import backend.models.table.linear.CustomLinearTable
import org.scalatest.funsuite.AnyFunSuite

class CustomLinearTableTest extends AnyFunSuite {
  test("Linear table should returns correct values") {
    val table = new CustomLinearTable("1234")

    val result = (0 to 255).map(table.toChar)

    assert(result.take(64).forall(_ == '1'))
    assert(result.slice(64, 128).forall(_ == '2'))
    assert(result.slice(128, 192).forall(_ == '3'))
    assert(result.slice(192, 256).forall(_ == '4'))
  }

  test("Linear table should throw when indexing outside bounds") {
    val table = new CustomLinearTable("1234")
    assertThrows[IllegalArgumentException] {
      val char = table.toChar(-1)
    }

    assertThrows[IllegalArgumentException] {
      val char = table.toChar(256)
    }
  }
}
