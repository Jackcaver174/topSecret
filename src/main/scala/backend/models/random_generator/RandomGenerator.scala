package backend.models.random_generator

trait RandomGenerator {
  def randomNumber(from: Int, to: Int): Int
}
