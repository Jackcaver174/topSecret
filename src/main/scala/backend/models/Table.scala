package backend.models

class Table(val chars: String) {
  
  // TODO
  // should split it for linear tables and non linear
  def getCharacterFromGreyValue(grey: Double): Char = {
    val index = ((grey / 255.0) * (chars.length - 1)).toInt
    chars(index)
  }
}