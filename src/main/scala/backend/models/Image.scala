package backend.models

case class Image(
             width: Int,
             height: Int,
             pixels: Vector[Vector[Pixel]]
           )
