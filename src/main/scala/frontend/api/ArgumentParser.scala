package frontend.api
import backend.models.Config
import backend.services.filters.ascii.{FlipperFilter, FontAspectRatioFilter, ScaleFilter}

object ArgumentParser {
  private def getNextArg(args: Seq[String], index: Int): String = {
    args.lift(index + 1).getOrElse {
      throw new IllegalArgumentException(s"Expected a value after ${args(index)}")
    }
  }

  def parseArgs(args: Seq[String]): Config = {
    var config = Config()
    var i = 0
    var inputed = Map(
      "--image" -> false,
      "--image-random" -> false,
      "--output-file" -> false,
      "--output-console" -> false,
    )

    while (i < args.length) {
      args(i) match {
        case "--image" =>
          config = config.copy(input_image_path = getNextArg(args, i))
          inputed = inputed.updated("--image", true)
          i += 1

        case "--scale" =>
          val factor: Double = getNextArg(args, i).toDouble
          config = config.copy(asciiFilters = config.asciiFilters.appended(ScaleFilter().withFactor(factor)))
          i += 1

        case "--flip" =>
          val axis: String = getNextArg(args, i)
          if (axis == "X") {
            config = config.copy(asciiFilters = config.asciiFilters.appended(FlipperFilter().setVerticalAxis()))
          } else if (axis == "Y") {
            config = config.copy(asciiFilters = config.asciiFilters.appended(FlipperFilter().setHorizontalAxis()))
          } else {
            throw new IllegalArgumentException(s"Wrong axis: $axis (expected X or Y)")
          }
          i += 1

        case "--font-aspect-ratio" =>
          val xy = getNextArg(args, i)
          val parts = xy.split(':')
          if (parts.length != 2) {
            throw new IllegalArgumentException(s"Invalid format for --font-aspect-ratio: $xy (expected X:Y)")
          }
          val x = parts(0).toInt
          val y = parts(1).toInt
          config = config.copy(asciiFilters = config.asciiFilters.appended(FontAspectRatioFilter().withX(x).withY(y)))
          i += 1

        case "--output-console" =>
          config = config.copy(output_to_console = true)
          inputed = inputed.updated("--output-console", true)

        case "--output-file" =>
          config = config.copy(output = getNextArg(args, i))
          inputed = inputed.updated("--output-file", true)
          i += 1

        case "--table" =>
          val customTable = getNextArg(args, i)
          i += 1
          throw new IllegalArgumentException("Not implemented yet")

        case "--image-random" =>
          inputed = inputed.updated("--image-random", true)
          config = config.copy(load_from_random = true)

        case _ =>
          throw new IllegalArgumentException(s"Unknown flag: ${args(i)}")
      }
      i += 1
    }

    if (!inputed("--image") && !inputed("--image-random")) {
      throw new IllegalArgumentException("You have to specify the input (--image || --image-random)")
    } else if (inputed("--image") && inputed("--image-random")) {
      throw new IllegalArgumentException("--image and --image-random cannot coexist")
    } else if (!inputed("--output-console") && !inputed("--output-file")) {
      throw new IllegalArgumentException("You have to specify the output")
    }

    config
  }
}