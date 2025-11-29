package backend.models.random_generator

import scala.util.Random

class StandardRandomGenerator(override val seed: Long) extends RandomGenerator(seed) {
  private val rand = new Random(seed)
  override def randomNumber(from: Int, to: Int): Int = rand.between(from, to)
}
