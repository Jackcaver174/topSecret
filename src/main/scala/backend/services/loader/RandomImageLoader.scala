package backend.services.loader

import backend.models.{Image, Pixel}
import backend.models.random_generator.RandomGenerator

class RandomImageLoader extends ImageLoader[RandomGenerator] {
  override def loadImage(gen: RandomGenerator): Image = {
    val height: Int = gen.randomNumber(10, 1000)
    val width: Int = gen.randomNumber(10, 1000)

    val pixels = Vector.tabulate(height, width) { (_, _) =>
      Pixel(
        red = gen.randomNumber(0, 256),
        green = gen.randomNumber(0, 256),
        blue = gen.randomNumber(0, 256)
      )
    }
    
    Image(
      width = width, height = height, pixels = pixels
    )
  }
}
