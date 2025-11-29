package backend.services.exporter.text

import java.io.{File, FileOutputStream}

class FileOutputExporter(file: File) extends StreamTextExporter(new FileOutputStream(file)) {}
