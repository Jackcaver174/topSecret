package ui.arguments

import backend.models.ConfigBuilder
import backend.services.loader.image._
import java.io.File

class ImageArgument(inputPath: String) extends Argument {
  override def applyTo(builder: ConfigBuilder): Unit = {
    if (builder.loader.isDefined) {
      throw new IllegalArgumentException("You have specified more then 1 image source")
    }
    
    val file = new File(inputPath)

    if (!file.exists())
      throw new IllegalArgumentException(s"File $inputPath does not exist")

    val lower = inputPath.toLowerCase

    val loader: ImageLoader =
      if (lower.endsWith(".png")) PNGImageLoader(file)
      else if (lower.endsWith(".jpg") ||
        lower.endsWith(".jpeg")) JPGImageLoader(file)
      else if (lower.endsWith(".bmp")) BitmapImageLoader(file)
      else throw new IllegalArgumentException(s"Unsupported image format: $inputPath")

    builder.loader = Some(loader)
  }
}
