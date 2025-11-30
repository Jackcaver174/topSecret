package backend.models.random_generator

import scala.util.Random

class StandardRandomGenerator(val seed: Long) extends RandomGenerator {
  private val rand = new Random(seed)
  override def randomNumber(from: Int, to: Int): Int = rand.between(from, to)
}
