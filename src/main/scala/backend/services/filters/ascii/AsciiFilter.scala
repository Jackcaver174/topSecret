package backend.services.filters.ascii

import backend.models.image.PixelImage
import backend.models.pixel.AsciiPixel
import backend.services.filters.Filter

abstract class AsciiFilter extends Filter[PixelImage[AsciiPixel]]
