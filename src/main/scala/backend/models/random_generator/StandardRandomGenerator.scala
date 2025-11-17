package backend.models.random_generator

import scala.util.Random

class StandardRandomGenerator extends RandomGenerator {
  private val rand = new Random()
  override def randomNumber(from: Int, to: Int): Int = rand.between(from, to)
}
