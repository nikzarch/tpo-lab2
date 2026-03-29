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

class SecFunctionTest {
    private val cos = CosFunction()
    private val sec = SecFunction(cos)

    @ParameterizedTest
    @CsvSource(
        "-3.141592653589793, -1.0",
        "-2.356194490192345, -1.41421356",
        "-2.094395102393195, -2.0",
        "-0.785398163397448, 1.41421356",
        "-0.523598775598299, 1.15470054",
        "0, 1.0",
        "0.523598775598299, 1.15470054",
        "0.785398163397448, 1.41421356",
        "2.094395102393195, -2.0",
        "2.356194490192345, -1.41421356",
        "3.141592653589793, -1.0"
    )
    fun tableTest(x: String, expected: String) {
        val actual = sec.calc(bd(x))
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-5))
    }

    @ParameterizedTest
    @CsvSource(
        "-1.570796326794897",
        "1.570796326794897"
    )
    fun invalidPointsTest(x: String) {
        assertThrows(IllegalArgumentException::class.java) {
            sec.calc(bd(x))
        }
    }

    @ParameterizedTest
    @CsvSource(
        "-3.141592653589793, -1.0, -1.0",
        "-2.356194490192345, -0.70710678, -1.41421356",
        "-2.094395102393195, -0.5, -2.0",
        "-0.785398163397448, 0.70710678, 1.41421356",
        "-0.523598775598299, 0.86602540, 1.15470054",
        "0, 1.0, 1.0",
        "0.523598775598299, 0.86602540, 1.15470054",
        "0.785398163397448, 0.70710678, 1.41421356",
        "2.094395102393195, -0.5, -2.0",
        "2.356194490192345, -0.70710678, -1.41421356",
        "3.141592653589793, -1.0, -1.0"
    )
    fun tableTestWithMock(x: String, cosValue: String, expected: String) {
        val cos: MathFunction = mock()
        whenever(cos.calc(bd(x))).thenReturn(bd(cosValue))

        val sec = SecFunction(cos)
        val actual = sec.calc(bd(x))

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-6))
    }

    @ParameterizedTest
    @CsvSource(
        "-1.570796326794897",
        "1.570796326794897"
    )
    fun invalidPointsTestWithMock(x: String) {
        val cos: MathFunction = mock()
        whenever(cos.calc(bd(x))).thenReturn(bd("0"))

        val sec = SecFunction(cos)

        assertThrows(IllegalArgumentException::class.java) {
            sec.calc(bd(x))
        }
    }
}