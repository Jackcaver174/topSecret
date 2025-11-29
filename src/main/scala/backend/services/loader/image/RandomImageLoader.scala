package backend.services.loader.image

import backend.models.image.PixelImage
import backend.models.pixel.RGBPixel
import backend.models.random_generator.RandomGenerator

class RandomImageLoader(gen: RandomGenerator) extends ImageLoader {
  override def load(): PixelImage[RGBPixel] = {
    val height: Int = gen.randomNumber(10, 1000)
    val width: Int = gen.randomNumber(10, 1000)

    val pixels = Array.tabulate(height, width) { (_, _) =>
      RGBPixel(
        red = gen.randomNumber(0, 256),
        green = gen.randomNumber(0, 256),
        blue = gen.randomNumber(0, 256)
      )
    }
    
    PixelImage[RGBPixel](
      width = width, height = height, pixels = pixels
    )
  }
}
