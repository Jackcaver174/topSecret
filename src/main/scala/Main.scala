import backend.services.ascii_converter.AsciiConverter
import frontend.api.{UIImageDumper, UIImageLoader, ArgumentParser}

@main
def main(args: String*): Unit = {

  // 1. Parse the arguments
  // 2. Load the image
  // 3. Convert it to ASCII
  // 4. Apply filters
  // 5. Output

  val config = ArgumentParser.parseArgs(args)
  val image =  UIImageLoader.loadImage(config)
  var asciiImage = AsciiConverter.convert(image, config.table)

  // 4. Apply filters
  for (filter <- config.filters) {
    asciiImage = filter.apply(asciiImage)
  }

  UIImageDumper.dumpImage(asciiImage, config)
}

