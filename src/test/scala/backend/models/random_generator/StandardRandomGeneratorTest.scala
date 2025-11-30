package backend.models.random_generator

import org.scalatest.funsuite.AnyFunSuite

class StandardRandomGeneratorTest extends AnyFunSuite {
  test("Random generator is predictable with seed") {
    val gen = new StandardRandomGenerator(1)
    assert(gen.randomNumber(1, 1000000) == 550555)
    assert(gen.randomNumber(1, 1000000) == 764804)
    assert(gen.randomNumber(1, 1000000) == 642728)
    assert(gen.randomNumber(1, 1000000) == 971188)
    assert(gen.randomNumber(1, 1000000) == 64701)
  }
}
