package frontend.api

import backend.models.random_generator.StandardRandomGenerator
import backend.models.Config
import backend.models.image.PixelImage
import backend.models.pixel.RGBPixel
import backend.services.loader.{BitmapImageLoader, JPGImageLoader, PNGImageLoader, RandomImageLoader}

import java.io.File

object UIImageLoader {

  def loadImage(config: Config): PixelImage[RGBPixel] = {
    if (config.load_from_random) {
      return RandomImageLoader().loadImage(new StandardRandomGenerator())
    }

    val path = config.input_image_path
    path.toLowerCase match
      case p if p.endsWith(".png") => PNGImageLoader().loadImage(new File(p))
      case p if p.endsWith(".jpg") => JPGImageLoader().loadImage(new File(p))
      case p if p.endsWith(".bmp") => BitmapImageLoader().loadImage(new File(p))
      case _ => throw new Exception("Unsupported image format")
  }
}