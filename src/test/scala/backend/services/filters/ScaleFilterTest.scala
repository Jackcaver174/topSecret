package backend.services.filters

import backend.models.AsciiImage
import backend.services.filters.ascii.ScaleFilter
import org.scalatest.funsuite.AnyFunSuite

class ScaleFilterTest extends AnyFunSuite {
  // Arrange
  // Act
  // Assert

  test("factor: 1") {
    // Arrange
    val factor = 1
    val filter = ScaleFilter().withFactor(factor)

    val characters: Vector[Vector[Char]] = Vector.fill(4, 4)('.')
    val image = AsciiImage(width = 4, height = 4, characters = characters)

    // Act
    val scaledImage: AsciiImage = filter.apply(image)

    // Assert
    assert(scaledImage.width == image.width, "Width missmatch after scaling")
    assert(scaledImage.height == image.height, "Width missmatch after scaling")
    assert(scaledImage.characters == image.characters, "Image is different after scaling with factor 1.0")
  }

  test("factor: 0.5") {
    // Arrange
    val factor = 0.5
    val filter = ScaleFilter().withFactor(factor)

    val characters: Vector[Vector[Char]] = Vector.fill(4, 4)('.')
    val image = AsciiImage(width = 4, height = 4, characters = characters)

    val shouldBeResultCharacters: Vector[Vector[Char]] = Vector.fill(2, 2)('.')
    val shouldBeResult = AsciiImage(width = 2, height = 2, characters = shouldBeResultCharacters)

    // Act
    val scaledImage: AsciiImage = filter.apply(image)

    // Assert
    assert(scaledImage.width == shouldBeResult.width, "Width missmatch after scaling")
    assert(scaledImage.height == shouldBeResult.height, "Width missmatch after scaling")
    assert(scaledImage.characters == shouldBeResult.characters, "Image content is wrong after applying scaling filter with factor 0.5")
  }

  test("factor: 2") {
    // Arrange
    val factor = 2
    val filter = ScaleFilter().withFactor(factor)

    val characters: Vector[Vector[Char]] = Vector(
      Vector('.', '?', '#'),
      Vector('-', '"', 'B'),
      Vector('^', '~', '$'),
    )
    val image = AsciiImage(width = 3, height = 3, characters = characters)

    val shouldBeResultCharacters: Vector[Vector[Char]] = Vector(
      Vector('.', '.', '?', '?', '#', '#'),
      Vector('.', '.', '?', '?', '#', '#'),
      Vector('-', '-', '"', '"', 'B', 'B'),
      Vector('-', '-', '"', '"', 'B', 'B'),
      Vector('^', '^', '~', '~', '$', '$'),
      Vector('^', '^', '~', '~', '$', '$'),
    )
    val shouldBeResult = AsciiImage(width = 6, height = 6, characters = shouldBeResultCharacters)

    // Act
    val scaledImage: AsciiImage = filter.apply(image)

    // Assert
    assert(scaledImage.width == shouldBeResult.width, "Width missmatch after scaling")
    assert(scaledImage.height == shouldBeResult.height, "Width missmatch after scaling")
    assert(scaledImage.characters == shouldBeResult.characters, "Image content is wrong after applying scaling filter with factor 0.5")
  }

  test("factor: 0") {
    val factor = 0
    assertThrows[IllegalArgumentException] {
      val filter = ScaleFilter().withFactor(factor)
    }
  }

  test("factor: -1") {
    val factor = -1
    assertThrows[IllegalArgumentException] {
      val filter = ScaleFilter().withFactor(factor)
    }
  }
}
