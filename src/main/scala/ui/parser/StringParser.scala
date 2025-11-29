package ui.parser

class StringParser(args: Seq[String]) {
  private var i: Int = 0
  def empty: Boolean = i >= args.length
  
  def getArg: String = {
    if (i < args.length) {
      i = i + 1
      args(i - 1)
    } else {
      throw new IllegalAccessException("Trying to get non-existing arg")
    }
  }
}
