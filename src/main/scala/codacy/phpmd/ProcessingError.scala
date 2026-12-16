package codacy.phpmd

final case class ProcessingError(file: String, message: String)

object ProcessingError {

  // PHPMD only fills `filename` when the message ends with "file: <path>.", which pdepend's stack trace prevents
  private val fileInMessage = """file: (.+?)\.(?:\s|$)""".r.unanchored
  private val stackTrace = """(?s)\s+#0 .*""".r

  def fromReport(filename: String, msg: String): Option[ProcessingError] = {
    val file = Option(filename)
      .filter(_.nonEmpty)
      .orElse(msg match {
        case fileInMessage(path) => Some(path)
        case _ => None
      })
    file.map(ProcessingError(_, stackTrace.replaceFirstIn(msg, "")))
  }
}
