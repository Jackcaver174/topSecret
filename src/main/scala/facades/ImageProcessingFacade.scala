package facades

import backend.models.Config
import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.services.exporter.text.TextExporter
import backend.services.filters.ascii.AsciiFilter

class ImageProcessingFacade(config: Config) {
  def process(): Unit = {
    val rgbImage = config.loader.load()
    val greyScaleImage = config.rgbToGreyScaleConvertor.convert(rgbImage)

    val asciiImage = config.greyScaleToAsciiConvertor.convert(greyScaleImage)
    val filteredImage = applyAsciiFilters(asciiImage, config.asciiFilters)
    val string = config.asciiToStringConvertor.convert(filteredImage)
    applyExporters(config.exporters, string)
  }

  private def applyAsciiFilters(image: PixelImage[AsciiPixel], filters: List[AsciiFilter]): PixelImage[AsciiPixel] = {
    filters.foldLeft(image)((img, filter) => filter.apply(img))
  }

  private def applyExporters(exporters: List[TextExporter], string: String): Unit = {
    for (exporter <- exporters) {
      exporter.output(string);
    }
  }
}
