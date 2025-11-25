import backend.services.convertor.greyScaleToAscii.GreyScaleToAsciiConvertor
import backend.services.convertor.rgbToGreyScale.StandardRGBToGreyScaleConvertor
import frontend.api.{ArgumentParser, UIImageDumper, UIImageLoader}

@main
def main(args: String*): Unit = {

  // 1. Parse the arguments
  // 2. Load the image
  // 3. Convert it to ASCII
  // 4. Apply filters
  // 5. Output

  val config = ArgumentParser.parseArgs(args)
  val image =  UIImageLoader.loadImage(config)
  
  val greyScaleImage = StandardRGBToGreyScaleConvertor.convert(image)
  var asciiImage = new GreyScaleToAsciiConvertor(config.table).convert(greyScaleImage)

  // 4. Apply filters
  for (filter <- config.asciiFilters) {
    asciiImage = filter.apply(asciiImage)
  }

  UIImageDumper.dumpImage(asciiImage, config)
}

