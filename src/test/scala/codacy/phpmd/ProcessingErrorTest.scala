package codacy.phpmd

import org.scalatest.wordspec._

class ProcessingErrorTest extends AnyWordSpec {
  "ProcessingError.fromReport" should {
    "keep the filename PHPMD reports" in {
      assert(
        ProcessingError.fromReport("/src/a.php", "Unexpected token: [, line: 3, col: 5, file: /src/a.php.") ===
          Some(ProcessingError("/src/a.php", "Unexpected token: [, line: 3, col: 5, file: /src/a.php."))
      )
    }

    "take the file from the message and drop pdepend's stack trace when the filename is empty" in {
      val msg =
        "Unexpected token: -&gt;, line: 12, col: 9, file: /src/app/Exceptions/Handler.php. " +
          "#0 /workdir/vendor/pdepend/pdepend/src/main/php/PDepend/Source/Language/PHP/AbstractPHPParser.php(1234): x()\n" +
          "#1 {main}"
      assert(
        ProcessingError.fromReport("", msg) ===
          Some(
            ProcessingError(
              "/src/app/Exceptions/Handler.php",
              "Unexpected token: -&gt;, line: 12, col: 9, file: /src/app/Exceptions/Handler.php."
            )
          )
      )
    }

    "drop an error that names no file" in {
      assert(ProcessingError.fromReport("", "Something went wrong") === None)
    }
  }
}
