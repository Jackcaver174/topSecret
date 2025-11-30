package backend.services.loaders

import backend.services.loader.image.JPGImageLoader
import org.scalatest.funsuite.AnyFunSuite

import java.awt.image.BufferedImage
import javax.imageio.ImageIO
import java.io.File

class JPGImageLoaderTest extends AnyFunSuite {

  test("JPGImageLoader loads JPG without exceptions and returns correct dimensions") {
    val file = File.createTempFile("test-image", ".jpg")
    file.deleteOnExit()

    val width = 50
    val height = 30

    val img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)
    ImageIO.write(img, "jpg", file)

    val loader = new JPGImageLoader(file)
    val pixelImage = loader.load()

    assert(pixelImage.width == width)
    assert(pixelImage.height == height)
  }

  test("JPGImageLoader should reject non-JPG files") {
    val tmp = File.createTempFile("not-jpg", ".txt")
    tmp.deleteOnExit()

    assertThrows[IllegalArgumentException] {
      new JPGImageLoader(tmp)
    }
  }
}
