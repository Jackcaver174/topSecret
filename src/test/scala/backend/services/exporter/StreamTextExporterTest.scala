package backend.services.exporter

import backend.services.exporter.text.StreamTextExporter
import org.scalatest.funsuite.AnyFunSuite

import java.io.ByteArrayOutputStream

class StreamTextExporterTest extends AnyFunSuite {

  test("output writes text to the stream") {
    val out = new ByteArrayOutputStream()
    val exporter = new StreamTextExporter(out)

    exporter.output("hello")
    exporter.output(" world")

    assert(out.toString("UTF-8") == "hello world")
  }

  test("close closes the underlying stream") {
    val out = new ByteArrayOutputStream()
    val exporter = new StreamTextExporter(out)

    exporter.close()

    // writing again should throw
    val ex = intercept[Exception] {
      exporter.output("boom")
    }
    assert(ex.getMessage.contains("already closed"))
  }

  test("close is idempotent") {
    val out = new ByteArrayOutputStream()
    val exporter = new StreamTextExporter(out)

    exporter.close()
    exporter.close() // should NOT throw
  }
}
