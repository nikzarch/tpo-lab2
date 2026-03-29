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

class CotFunctionTest {
    private val cos = CosFunction()
    private val sin = SinFunction(cos)
    private val cot = CotFunction(sin, cos)

    @ParameterizedTest
    @CsvSource(
        "-2.356194490192345, 1.0",
        "-2.094395102393195, 0.57735027",
        "-1.570796326794897, 0.0",
        "-0.785398163397448, -1.0",
        "-0.523598775598299, -1.73205080",
        "0.523598775598299, 1.73205080",
        "0.785398163397448, 1.0",
        "1.570796326794897, 0.0",
        "2.094395102393195, -0.57735027",
        "2.356194490192345, -1.0"
    )
    fun tableTest(x: String, expected: String) {
        val actual = cot.calc(bd(x))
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
            cot.calc(bd(x))
        }
    }

    @ParameterizedTest
    @CsvSource(
        "-2.356194490192345, -0.70710678, -0.70710678, 1.0",
        "-2.094395102393195, -0.86602540, -0.5, 0.57735027",
        "-1.570796326794897, -1.0, 0.0, 0.0",
        "-0.785398163397448, -0.70710678, 0.70710678, -1.0",
        "-0.523598775598299, -0.5, 0.86602540, -1.73205080",
        "0.523598775598299, 0.5, 0.86602540, 1.73205080",
        "0.785398163397448, 0.70710678, 0.70710678, 1.0",
        "1.570796326794897, 1.0, 0.0, 0.0",
        "2.094395102393195, 0.86602540, -0.5, -0.57735027",
        "2.356194490192345, 0.70710678, -0.70710678, -1.0"
    )
    fun tableTestWithMock(x: String, sinValue: String, cosValue: String, expected: String) {
        val sin: MathFunction = mock()
        val cos: MathFunction = mock()

        whenever(sin.calc(bd(x))).thenReturn(bd(sinValue))
        whenever(cos.calc(bd(x))).thenReturn(bd(cosValue))

        val cot = CotFunction(sin, cos)
        val actual = cot.calc(bd(x))

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-5))
    }

    @ParameterizedTest
    @CsvSource(
        "-3.141592653589793",
        "0",
        "3.141592653589793"
    )
    fun invalidPointsTestWithMock(x: String) {
        val sin: MathFunction = mock()
        val cos: MathFunction = mock()

        whenever(sin.calc(bd(x))).thenReturn(bd("0"))
        whenever(cos.calc(bd(x))).thenReturn(bd("1"))

        val cot = CotFunction(sin, cos)

        assertThrows(IllegalArgumentException::class.java) {
            cot.calc(bd(x))
        }
    }
}