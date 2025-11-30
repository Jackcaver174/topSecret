package backend.services.exporter

import backend.services.exporter.text.FileOutputExporter
import org.scalatest.funsuite.AnyFunSuite

import java.io.File
import scala.io.Source

class FileOutputExporterTest extends AnyFunSuite {
  test("FileOutputExporter writes content to file") {
    val file = File.createTempFile("exporter-test", ".txt")
    file.deleteOnExit()

    val exporter = new FileOutputExporter(file)

    exporter.output("Hello")
    exporter.output(" World")
    exporter.close()

    val src = Source.fromFile(file, "UTF-8")
    try {
      val content = src.mkString
      assert(content == "Hello World")
    } finally {
      src.close()
    }
  }

  test("FileOutputExporter refuses writes after close") {
    val file = File.createTempFile("exporter-test2", ".txt")
    file.deleteOnExit()

    val exporter = new FileOutputExporter(file)
    exporter.close()

    val ex = intercept[Exception] {
      exporter.output("nope")
    }
    assert(ex.getMessage.contains("already closed"))
  }
}
