package backend.services.filters

import backend.models.AsciiImage
import backend.services.filters.ascii.FlipperFilter
import org.scalatest.funsuite.AnyFunSuite

class FlipperFilterTest extends AnyFunSuite {

  test("neither axes") {
    val filter = FlipperFilter()
    val characters: Vector[Vector[Char]] = Vector.fill(4, 4)('.')
    val image = AsciiImage(width = 4, height = 4, characters = characters)

    val flippedImage = filter.apply(image)
  }

  test("axes: X, same content") {
    // Arrange
    val filter = FlipperFilter().setHorizontalAxis()

    val characters: Vector[Vector[Char]] = Vector.fill(4, 4)('.')
    val image = AsciiImage(width = 4, height = 4, characters = characters)

    // Act
    val flipperImage = filter.apply(image)

    // Assert
    assert(flipperImage.width == image.width, "Width missmatch in after apply flipper filter")
    assert(flipperImage.height == image.height, "Height missmatch in after apply flipper filter")
    assert(flipperImage.characters == image.characters, "Wrong content, flipper filter")
  }

  test("axes: Y, same content") {
    // Arrange
    val filter = FlipperFilter().setVerticalAxis()

    val characters: Vector[Vector[Char]] = Vector.fill(4, 4)('.')
    val image = AsciiImage(width = 4, height = 4, characters = characters)

    // Act
    val flipperImage = filter.apply(image)

    // Assert
    assert(flipperImage.width == image.width, "Width missmatch in after apply flipper filter")
    assert(flipperImage.height == image.height, "Height missmatch in after apply flipper filter")
    assert(flipperImage.characters == image.characters, "Wrong content, flipper filter")
  }

  test("axes: X, different content, even dimensions") {
    // Arrange
    val filter = FlipperFilter().setHorizontalAxis()

    val characters: Vector[Vector[Char]] = Vector(
      Vector('.', '.', '.', '.'),
      Vector('.', '.', '.', '.'),
      Vector('-', '-', '-', '-'),
      Vector('-', '-', '-', '-'),
    )
    val image = AsciiImage(width = 4, height = 4, characters = characters)

    val shouldBeResultCharacters: Vector[Vector[Char]] = Vector(
      Vector('-', '-', '-', '-'),
      Vector('-', '-', '-', '-'),
      Vector('.', '.', '.', '.'),
      Vector('.', '.', '.', '.'),
    )
    val shouldBeResult = AsciiImage(width = 4, height = 4, characters = shouldBeResultCharacters)

    // Act
    val flipperImage = filter.apply(image)

    // Assert
    assert(flipperImage.width == image.width, "Width missmatch in after apply flipper filter")
    assert(flipperImage.height == image.height, "Height missmatch in after apply flipper filter")
    assert(flipperImage.characters == shouldBeResult.characters, "Wrong content, flipper filter")
  }

  test("axes: Y, different content, even dimensions") {
    // Arrange
    val filter = FlipperFilter().setVerticalAxis()

    val characters: Vector[Vector[Char]] = Vector(
      Vector('-', '-', '.', '.'),
      Vector('-', '-', '.', '.'),
      Vector('-', '-', '.', '.'),
      Vector('-', '-', '.', '.'),
    )
    val image = AsciiImage(width = 4, height = 4, characters = characters)

    val shouldBeResultCharacters: Vector[Vector[Char]] = Vector(
      Vector('.', '.', '-', '-'),
      Vector('.', '.', '-', '-'),
      Vector('.', '.', '-', '-'),
      Vector('.', '.', '-', '-'),
    )
    val shouldBeResult = AsciiImage(width = 4, height = 4, characters = shouldBeResultCharacters)

    // Act
    val flipperImage = filter.apply(image)

    // Assert
    assert(flipperImage.width == image.width, "Width missmatch in after apply flipper filter")
    assert(flipperImage.height == image.height, "Height missmatch in after apply flipper filter")
    assert(flipperImage.characters == shouldBeResult.characters, "Wrong content, flipper filter")
  }

  test("axes: X, different content, odd dimensions") {
    // Arrange
    val filter = FlipperFilter().setHorizontalAxis()

    val characters: Vector[Vector[Char]] = Vector(
      Vector('.', '$', '.'),
      Vector('$', '$', '$'),
      Vector('-', '$', '-'),
    )
    val image = AsciiImage(width = 3, height = 3, characters = characters)

    val shouldBeResultCharacters: Vector[Vector[Char]] = Vector(
      Vector('-', '$', '-'),
      Vector('$', '$', '$'),
      Vector('.', '$', '.'),
    )
    val shouldBeResult = AsciiImage(width = 3, height = 3, characters = shouldBeResultCharacters)

    // Act
    val flipperImage = filter.apply(image)

    // Assert
    assert(flipperImage.width == image.width, "Width missmatch in after apply flipper filter")
    assert(flipperImage.height == image.height, "Height missmatch in after apply flipper filter")
    assert(flipperImage.characters == shouldBeResult.characters, "Wrong content, flipper filter")
  }

  test("axes: Y, different content, odd dimensions") {
    // Arrange
    val filter = FlipperFilter().setVerticalAxis()

    val characters: Vector[Vector[Char]] = Vector(
      Vector('-', '$', '.'),
      Vector('$', '$', '$'),
      Vector('-', '$', '.'),
    )
    val image = AsciiImage(width = 3, height = 3, characters = characters)

    val shouldBeResultCharacters: Vector[Vector[Char]] = Vector(
      Vector('.', '$', '-'),
      Vector('$', '$', '$'),
      Vector('.', '$', '-'),
    )
    val shouldBeResult = AsciiImage(width = 3, height = 3, characters = shouldBeResultCharacters)

    // Act
    val flipperImage = filter.apply(image)

    // Assert
    assert(flipperImage.width == image.width, "Width missmatch in after apply flipper filter")
    assert(flipperImage.height == image.height, "Height missmatch in after apply flipper filter")
    assert(flipperImage.characters == shouldBeResult.characters, "Wrong content, flipper filter")
  }
}
