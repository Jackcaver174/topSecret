package backend.services.exporter

import backend.services.exporter.text.StdOutputExporter
import org.scalatest.funsuite.AnyFunSuite

import java.io.{ByteArrayOutputStream, PrintStream}

class StdOutputExporterTest extends AnyFunSuite {
  test("StdOutputExporter writes to System.out") {
    val originalOut = System.out

    val buffer = new ByteArrayOutputStream()
    val fakeOut = new PrintStream(buffer)

    try {
      System.setOut(fakeOut)

      val exporter = new StdOutputExporter()
      exporter.output("Hello stdout!")
      exporter.output("\nAnother line!")

      fakeOut.flush()

      val output = buffer.toString("UTF-8")
      assert(output.contains("Hello stdout!"))
      assert(output.contains("Another line!"))
    }
    finally {
      System.setOut(originalOut)
    }
  }
}
