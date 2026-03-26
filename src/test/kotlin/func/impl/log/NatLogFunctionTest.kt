package func.impl.log

import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import util.approximatelyEqual
import util.bd
import java.lang.IllegalArgumentException

class NatLogFunctionTest {

    private val ln = NatLogFunction(bd("1E-9"))

    @ParameterizedTest
    @CsvSource(
        "1, 0.0",
        "2, 0.693147180",
        "2.718281828, 1.0",
        "10, 2.302585092994046",
        "0.5, -0.6931471805599453"
    )
    fun tableTest(x: String, expected: String) {
        val actual = ln.calc(bd(x))
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-5))
    }

    @ParameterizedTest
    @CsvSource(
        "0",
        "-1",
        "-10"
    )
    fun nonPositiveArgsTest(x: String) {
        assertThrows(IllegalArgumentException::class.java) {
            ln.calc(bd(x))
        }
    }

    @ParameterizedTest
    @CsvSource(
        "1.2, 1.1",
        "2.0, 1.5",
        "10.0, 2.0"
    )
    fun increasingTest(x2: String, x1: String) {
        val left = ln.calc(bd(x1))
        val right = ln.calc(bd(x2))
        assertTrue(right > left)
    }
}