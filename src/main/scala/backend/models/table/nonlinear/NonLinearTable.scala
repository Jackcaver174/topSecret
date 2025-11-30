package backend.models.table.nonlinear

import backend.models.table.Table

abstract class NonLinearTable(val map: Map[Char, Int]) extends Table {
  require(map.nonEmpty, "Map cannot be empty")
  private val total = map.values.sum

  private val thresholds: Seq[(Char, Int)] = {
    var acc = 0.0
    map.toSeq.map { case (c, weight) =>
      acc += weight / total.toDouble * 256
      (c, math.min(255, math.ceil(acc).toInt - 1))
    }
  }

  override def toChar(number: Int): Char = {
    if (number < 0 || number > 255)
      throw new IllegalArgumentException("Number out of bounds")
    thresholds.find { case (_, upper) => number <= upper } match {
      case Some((c, _)) => c
      case None => thresholds.last._1
    }
  }
}
