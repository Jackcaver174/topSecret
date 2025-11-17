package frontend.api

import backend.models.Config
import backend.services.filters.{FlipperFilter, FontAspectRatioFilter, ScaleFilter}

object ArgumentParser {
  
  // TODO
  def parseArgs(args: Seq[String]): Config = {
    var config = Config()
    var i = 0
    
    while (i < args.length) {
      args(i) match {
        case "--image" =>
          i += 1
          config = config.copy(input_image_path = args(i))
        case "--scale" =>
          i += 1
          // TODO
          // Need to do some try catch probably
          val factor: Double = args(i).toDouble
          config = config.copy(filters = config.filters.appended(ScaleFilter().withFactor(factor)))
        case "--flip" =>
          i += 1
          val axis: String = args(i)

          // TODO
          // Input checking

          if (axis == "X") {
            config = config.copy(filters = config.filters.appended(FlipperFilter().setVerticalAxis()))
          } else if (axis == "Y") {
            config = config.copy(filters = config.filters.appended(FlipperFilter().setHorizontalAxis()))
          }
        case "--font-aspect-ratio" =>
          i += 1

          // TODO
          // Input checking

          val xy = args(i)
          val x = xy.split(':')(0).toInt
          val y = xy.split(':')(1).toInt

          config = config.copy(filters = config.filters.appended(FontAspectRatioFilter().withX(x).withY(y)))

        case "--output-console" =>
          config = config.copy(output_to_console = true)
        case "--output-file" =>
          i += 1
          config = config.copy(output = args(i))
        case "--table" =>
          i += 1
          println("Not implemented")
        case "--image-random" =>
          config = config.copy(load_from_random = true)
        case _ =>
          i += 1
          println("Not implemented ssd")
      }
      i += 1
    }
    
    config
  }
}
