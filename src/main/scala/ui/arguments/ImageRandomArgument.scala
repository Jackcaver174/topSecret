package ui.arguments

import backend.models.ConfigBuilder
import backend.models.random_generator.StandardRandomGenerator
import backend.services.loader.image.RandomImageLoader

class ImageRandomArgument extends Argument {
  override def applyTo(builder: ConfigBuilder): Unit = {
    if (builder.loader.isDefined) {
      throw new IllegalArgumentException("You have specified more then 1 image source")
    }
    
    val seed = scala.util.Random.nextLong()
    builder.loader = Some(RandomImageLoader(StandardRandomGenerator(seed)))
  }
}
