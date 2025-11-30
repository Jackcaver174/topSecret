package backend.models.table

import backend.models.table.linear.BourkeTable
import org.scalatest.funsuite.AnyFunSuite

class BourkeTableTest extends AnyFunSuite {
  test("characters string should not be empty") {
    val table = new BourkeTable
    assert(table.characters.nonEmpty)
  }

  test("characters should contain expected known ASCII characters") {
    val table = new BourkeTable
    val chars = table.characters

    assert(chars.head == '$')
    assert(chars.last == ' ')
  }

  test("toChar should return the correct first and last bucket characters") {
    val table = new BourkeTable
    val chars = table.characters
    val total = chars.length

    val idx0 = 0 * total / 256
    val idx255 = 255 * total / 256

    assert(table.toChar(0) == chars(idx0))
    assert(table.toChar(255) == chars(idx255))
  }

  test("toChar should map all values 0–255 into valid characters") {
    val table = new BourkeTable
    val chars = table.characters.toSet

    val result = (0 to 255).map(table.toChar)

    assert(result.forall(chars.contains))
  }

  test("bucket mapping should be monotonic (brightness increases → never decreases in table)") {
    val table = new BourkeTable

    val mapped = (0 to 255).map(table.toChar)

    // This should be non-decreasing in terms of *character index*, not character lexicographic value
    val charToIndex = table.characters.zipWithIndex.toMap
    val indices = mapped.map(charToIndex)

    assert(indices.sliding(2).forall { case Seq(a, b) => b >= a })
  }

  test("toChar should throw for out-of-range input") {
    val table = new BourkeTable

    assertThrows[IllegalArgumentException] {
      table.toChar(-1)
    }

    assertThrows[IllegalArgumentException] {
      table.toChar(256)
    }
  }
}
