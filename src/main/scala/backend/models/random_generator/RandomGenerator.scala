package backend.models.random_generator

abstract class RandomGenerator(val seed: Long) {
  def randomNumber(from: Int, to: Int): Int
}
