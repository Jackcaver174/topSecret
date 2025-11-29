package backend.services.convertor

trait Convertor[I, O] {
  def convert(item: I): O
}
