package backend.services.loader

import backend.models.image.PixelImage
import backend.models.pixel.RGBPixel
import backend.models.random_generator.RandomGenerator

class RandomImageLoader extends ImageLoader[RandomGenerator] {
  override def loadImage(gen: RandomGenerator): PixelImage[RGBPixel] = {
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
