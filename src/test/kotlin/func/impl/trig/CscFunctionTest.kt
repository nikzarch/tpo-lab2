package func.impl.trig

import func.MathFunction
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import util.approximatelyEqual
import util.bd

class CscFunctionTest {
    private val cos = CosFunction()
    private val sin = SinFunction(cos)
    private val csc = CscFunction(sin)

    @ParameterizedTest
    @CsvSource(
        "-2.356194490192345, -1.41421356",
        "-2.094395102393195, -1.15470054",
        "-1.570796326794897, -1.0",
        "-0.785398163397448, -1.41421356",
        "-0.523598775598299, -2.0",
        "0.523598775598299, 2.0",
        "0.785398163397448, 1.41421356",
        "1.570796326794897, 1.0",
        "2.094395102393195, 1.15470054",
        "2.356194490192345, 1.41421356"
    )
    fun tableTest(x: String, expected: String) {
        val actual = csc.calc(bd(x))
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-5))
    }

    @ParameterizedTest
    @CsvSource(
        "-3.141592653589793",
        "0",
        "3.141592653589793"
    )
    fun invalidPointsTest(x: String) {
        assertThrows(IllegalArgumentException::class.java) {
            csc.calc(bd(x))
        }
    }

    @ParameterizedTest
    @CsvSource(
        "-2.356194490192345, -0.70710678, -1.41421356",
        "-2.094395102393195, -0.86602540, -1.15470054",
        "-1.570796326794897, -1.0, -1.0",
        "-0.785398163397448, -0.70710678, -1.41421356",
        "-0.523598775598299, -0.5, -2.0",
        "0.523598775598299, 0.5, 2.0",
        "0.785398163397448, 0.70710678, 1.41421356",
        "1.570796326794897, 1.0, 1.0",
        "2.094395102393195, 0.86602540, 1.15470054",
        "2.356194490192345, 0.70710678, 1.41421356"
    )
    fun tableTestWithMock(x: String, sinValue: String, expected: String) {
        val sin: MathFunction = mock()
        whenever(sin.calc(bd(x))).thenReturn(bd(sinValue))

        val csc = CscFunction(sin)
        val actual = csc.calc(bd(x))

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-6))
    }

    @ParameterizedTest
    @CsvSource(
        "-3.141592653589793",
        "0",
        "3.141592653589793"
    )
    fun invalidPointsTestWithMock(x: String) {
        val sin: MathFunction = mock()
        whenever(sin.calc(bd(x))).thenReturn(bd("0"))

        val csc = CscFunction(sin)

        assertThrows(IllegalArgumentException::class.java) {
            csc.calc(bd(x))
        }
    }
}