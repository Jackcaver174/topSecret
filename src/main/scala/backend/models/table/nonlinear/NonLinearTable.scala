package backend.models.table.nonlinear

import backend.models.table.Table
import backend.models.table.linear.LinearTable

trait NonLinearTable extends Table {

  val map: Map[Char, Int]

  // Flatten the weighted map into a string, then reuse LinearTable logic
  lazy val characters: String = map.toSeq.flatMap { case (c, weight) =>
    Seq.fill(weight)(c)
  }.mkString

  private val linear = new LinearTable {
    override val characters: String = NonLinearTable.this.characters
  }

  override def toChar(number: Int): Char = linear.toChar(number)
}
