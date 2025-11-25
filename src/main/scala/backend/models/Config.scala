package backend.models

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.services.filters.Filter

case class Config(
                   input_image_path: String = "",
                   load_from_random: Boolean = false,
                   output: String = "",
                   output_to_console: Boolean = false,
                   asciiFilters: List[Filter[PixelImage[AsciiPixel]]] = List(),
                   table: Table = new Table(" .'`^\",:;Il!i><~+_-?][}{1)(|\\/tfjrxnuvczXYUJCLQ0OZmwqpdbkhao*#MW&8%B@$"),
            )
