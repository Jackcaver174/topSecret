package backend.services.loaders

import backend.models.pixel.RGBPixel
import backend.services.loader.image.PNGImageLoader
import org.scalatest.funsuite.AnyFunSuite

import java.awt.image.BufferedImage
import javax.imageio.ImageIO
import java.io.File

class PNGImageLoaderTest extends AnyFunSuite {

  test("PNGImageLoader loads PNG correctly") {
    val file = File.createTempFile("test-image", ".png")
    file.deleteOnExit()

    val width = 2
    val height = 2

    val img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)
    
    img.setRGB(0, 0, (255 << 16) | (0 << 8) | 0) // Red
    img.setRGB(1, 0, (0 << 16) | (255 << 8) | 0) // Green
    img.setRGB(0, 1, (0 << 16) | (0 << 8) | 255) // Blue
    img.setRGB(1, 1, (128 << 16) | (128 << 8) | 128) // Grey

    ImageIO.write(img, "png", file)

    val loader = new PNGImageLoader(file)
    val pixelImage = loader.load()

    assert(pixelImage.width == width)
    assert(pixelImage.height == height)

    val p = pixelImage.pixels
    assert(p(0)(0) == RGBPixel(255, 0, 0))
    assert(p(0)(1) == RGBPixel(0, 255, 0))
    assert(p(1)(0) == RGBPixel(0, 0, 255))
    assert(p(1)(1) == RGBPixel(128, 128, 128))
  }

  test("PNGImageLoader should reject non-PNG files") {
    val tmp = File.createTempFile("not-png", ".txt")
    tmp.deleteOnExit()

    assertThrows[IllegalArgumentException] {
      new PNGImageLoader(tmp)
    }
  }
}
