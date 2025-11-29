package backend.services.loader

trait Loader[T] {
  def load(): T
}
