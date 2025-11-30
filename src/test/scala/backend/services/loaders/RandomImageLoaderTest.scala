package backend.services.loaders

import backend.models.image.PixelImage
import backend.models.pixel.RGBPixel
import backend.models.random_generator.RandomGenerator
import backend.services.loader.image.RandomImageLoader
import org.scalatest.funsuite.AnyFunSuite
import org.mockito.Mockito.*
import org.scalatestplus.mockito.MockitoSugar

class RandomImageLoaderTest extends AnyFunSuite with MockitoSugar {

  test("load should delegate to RandomGenerator for width, height, and pixel values") {
    val gen = mock[RandomGenerator]

    when(gen.randomNumber(10, 1000)).thenReturn(10, 20)
    when(gen.randomNumber(0, 256)).thenReturn(1, 2, 3)

    val loader = new RandomImageLoader(gen)
    val img: PixelImage[RGBPixel] = loader.load()

    assert(img.height == 10)
    assert(img.width == 20)

    val first = img.pixels(0)(0)
    assert(first.red == 1)
    assert(first.green == 2)
    assert(first.blue == 3)

    verify(gen, times(2)).randomNumber(10, 1000)
    verify(gen, atLeastOnce).randomNumber(0, 256)
  }
}
