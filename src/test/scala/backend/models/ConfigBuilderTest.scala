package backend.models

import backend.models.ConfigBuilder
import backend.models.random_generator.StandardRandomGenerator
import backend.services.exporter.text.StdOutputExporter
import backend.services.filters.ascii.{FlipperFilter, FontAspectRatioFilter, ScaleFilter}
import backend.services.loader.image.RandomImageLoader
import org.scalatest.funsuite.AnyFunSuite

class ConfigBuilderTest extends AnyFunSuite {

  test("ConfigBuilder builds a valid Config with real components") {
    val seed = 42L
    val randomGen = new StandardRandomGenerator(seed)
    val loader = new RandomImageLoader(randomGen)

    val builder = new ConfigBuilder()
    builder.loader = Some(loader)
    builder.asciiFilters += ScaleFilter(2.0)
    builder.asciiFilters += FlipperFilter(vertical = true)
    builder.asciiFilters += FontAspectRatioFilter(2, 1)
    builder.exporters += new StdOutputExporter()

    val config = builder.build()

    assert(config.loader eq loader)

    assert(config.asciiFilters.exists {
      case _: ScaleFilter => true
      case _ => false
    })

    assert(config.asciiFilters.exists {
      case _: FlipperFilter => true
      case _ => false
    })

    assert(config.asciiFilters.exists {
      case _: FontAspectRatioFilter => true
      case _ => false
    })

    assert(config.exporters.nonEmpty)
    assert(config.rgbToGreyScaleConvertor != null)
    assert(config.greyScaleToAsciiConvertor != null)
    assert(config.asciiToStringConvertor != null)
  }

  test("ConfigBuilder throws if loader is missing") {
    val builder = new ConfigBuilder()
    builder.exporters += new StdOutputExporter()
    assertThrows[IllegalArgumentException] {
      builder.build()
    }
  }

  test("ConfigBuilder throws if no exporters specified") {
    val builder = new ConfigBuilder()
    builder.loader = Some(new RandomImageLoader(new StandardRandomGenerator(1)))
    assertThrows[IllegalArgumentException] {
      builder.build()
    }
  }

  test("ConfigBuilder works with empty asciiFilters") {
    val builder = new ConfigBuilder()
    builder.loader = Some(new RandomImageLoader(new StandardRandomGenerator(1)))
    builder.exporters += new StdOutputExporter()

    val config = builder.build()
    assert(config.asciiFilters.isEmpty)
  }
}
