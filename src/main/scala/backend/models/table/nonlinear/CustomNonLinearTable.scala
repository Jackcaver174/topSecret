package backend.models.table.nonlinear

case class CustomNonLinearTable(override val map: Map[Char, Int] = Map('a' -> 200, 'b' -> 100)) extends NonLinearTable(map)
