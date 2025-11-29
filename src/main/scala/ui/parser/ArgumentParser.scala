package ui.parser

import backend.models.random_generator.StandardRandomGenerator
import backend.models.Config
import backend.services.convertor.greyScaleToAscii.GreyScaleToAsciiImageConvertor
import backend.services.filters.ascii.{FlipperFilter, FontAspectRatioFilter, ScaleFilter}
import backend.services.loader.*
import backend.services.loader.image.{BitmapImageLoader, ImageLoader, JPGImageLoader, PNGImageLoader, RandomImageLoader}
import ui.arguments.Argument
import ui.parser.miniparsers.{CustomTableParser, FlipParser, FontAspectRatioParser, ImageParser, ImageRandomParser, MiniParser, OutputConsoleParser, OutputFileParser, ScaleParser, TableParser}

import java.io.File
import scala.collection.mutable.ListBuffer

class ArgumentParser {
  private val argumentMap: Map[String, MiniParser] = Map(
    // Input
    "--image" -> new ImageParser(),
    "--image-random" -> new ImageRandomParser(),

    // Filters
    "--scale" -> new ScaleParser(),
    "--flip" -> new FlipParser(),
    "--font-aspect-ratio" -> new FontAspectRatioParser(),

    // Table
    "--table" -> new TableParser(),
    "--custom-table" -> new CustomTableParser(),

    // Output
    "--output-file" -> new OutputFileParser(),
    "--output-console" -> new OutputConsoleParser(),
  )

  def parseArgs(args: Seq[String]): ListBuffer[Argument] = {
    val stringParser = new StringParser(args)
    val parsed = scala.collection.mutable.ListBuffer.empty[Argument]

    while (!stringParser.empty) {
      val stringArg = stringParser.getArg

      argumentMap.get(stringArg) match {
        case Some(arg) => parsed += arg.run(stringParser)
        case None => throw new IllegalArgumentException(s"Unknown argument: $stringArg")
      }
    }

    parsed
  }
}