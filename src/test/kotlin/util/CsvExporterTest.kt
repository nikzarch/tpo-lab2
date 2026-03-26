package util

import func.MathFunction
import io.CsvExporter
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.io.File

class CsvExporterTest {
    @Test
    fun csvExporterTest() {
        val f = object : MathFunction {
            override fun calc(input: java.math.BigDecimal) = input.multiply(input)
        }
        val out = File("build/test-output/test.csv")
        CsvExporter().export(f, bd("0"), bd("0.2"), bd("0.1"), out)
        val content = out.readText()
        assertTrue(content.contains("X;Result"))
        assertTrue(content.contains("0.1;0.01"))
        assertTrue(content.contains("0.2;0.04"))
    }
}
