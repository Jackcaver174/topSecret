package backend.models.table.linear

import backend.models.table.Table

trait LinearTable extends Table {
  val characters: String
  override def toChar(number: Int): Char = {
    if (number < 0 || number > 255) {
      throw new IllegalArgumentException(s"Value out of range: $number (expected 0–255)")
    }

    val bucketSize = 256 / characters.length
    val idx = math.min(number / bucketSize, characters.length - 1)
    characters.charAt(idx)  }
}
