package io

import func.MathFunction
import java.io.File
import java.math.BigDecimal

class CsvExporter {
    fun export(
        function: MathFunction,
        from: BigDecimal,
        to: BigDecimal,
        step: BigDecimal,
        output: File,
        delimiter: String = ";"
    ) {
        require(step > BigDecimal.ZERO) { "Step must be positive" }
        output.parentFile?.mkdirs()
        output.bufferedWriter().use { writer ->
            writer.appendLine("X${delimiter}Result")
            var x = from
            while (x <= to) {
                val result = runCatching { function.calc(x).stripTrailingZeros().toPlainString() }
                    .getOrElse { "undefined" }
                writer.appendLine("${x.stripTrailingZeros().toPlainString()}$delimiter$result")
                x = x.add(step)
            }
        }
    }
}
