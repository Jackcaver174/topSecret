package backend.models

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.models.table.linear.BourkeTable
import backend.services.convertor.AsciiToStringImageConvertor
import backend.services.convertor.greyScaleToAscii.GreyScaleToAsciiImageConvertor
import backend.services.convertor.rgbToGreyScale.{AbstractRGBToGreyScaleImageConvertor, StandardRGBToGreyScaleImageConvertor}
import backend.services.exporter.Exporter
import backend.services.exporter.text.TextExporter
import backend.services.filters.ascii.AsciiFilter
import backend.services.loader.image.ImageLoader

import scala.collection.mutable.ListBuffer

case class Config(
                   loader: ImageLoader,
                   asciiFilters: List[AsciiFilter] = List(),
                   rgbToGreyScaleConvertor: AbstractRGBToGreyScaleImageConvertor,
                   greyScaleToAsciiConvertor: GreyScaleToAsciiImageConvertor,
                   asciiToStringConvertor: AsciiToStringImageConvertor,
                   exporters: List[TextExporter]
                 )

class ConfigBuilder {
  var loader: Option[ImageLoader] = None
  val asciiFilters: ListBuffer[AsciiFilter] = ListBuffer()
  var rgbToGreyScaleConvertor: AbstractRGBToGreyScaleImageConvertor = new StandardRGBToGreyScaleImageConvertor()
  var greyScaleToAsciiConvertor: GreyScaleToAsciiImageConvertor = new GreyScaleToAsciiImageConvertor(BourkeTable())
  var asciiToStringConvertor: AsciiToStringImageConvertor = new AsciiToStringImageConvertor()
  val exporters: ListBuffer[TextExporter] = ListBuffer()

  def build(): Config = {
    if (exporters.isEmpty) {
      throw new IllegalArgumentException("You must specify an exporter")
    }

    Config(
      loader = loader.getOrElse(throw new IllegalArgumentException("Image source missing")),
      asciiFilters = asciiFilters.toList,
      rgbToGreyScaleConvertor = rgbToGreyScaleConvertor,
      greyScaleToAsciiConvertor = greyScaleToAsciiConvertor,
      asciiToStringConvertor = asciiToStringConvertor,
      exporters = exporters.toList
    )
  }
}