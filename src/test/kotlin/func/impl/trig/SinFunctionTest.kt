package func.impl.trig

import func.MathFunction
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import util.approximatelyEqual
import util.bd

class SinFunctionTest {
    private val cos = CosFunction()
    private val sin = SinFunction(cos)

    @ParameterizedTest
    @CsvSource(
        "-3.141592653589793, 0.0", // -pi
        "-2.356194490192345, -0.70710678", // -3pi/4
        "-1.570796326794897, -1.0", // -pi/2
        "-0.785398163397448, -0.70710678", //-pi/4
        "-0.523598775598299, -0.5", // -pi/6
        "0, 0.0",
        "0.523598775598299, 0.5", // pi/6
        "0.785398163397448, 0.70710678", // pi/4
        "1.570796326794897, 1.0", // pi/2
        "2.094395102393195, 0.86602540", // 2pi/3
        "2.356194490192345, 0.70710678", // 3pi/4
        "3.141592653589793, 0.0" // pi
    )
    fun tableTestWithMock(x: String, expected: String) {
        val actual = sin.calc(bd(x))
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-5))
    }

    @ParameterizedTest
    @CsvSource(
        "-3.141592653589793, 0.0", // -pi
        "-2.356194490192345, -0.70710678", // -3pi/4
        "-1.570796326794897, -1.0", // -pi/2
        "-0.785398163397448, -0.70710678", //-pi/4
        "-0.523598775598299, -0.5", // -pi/6
        "0, 0.0",
        "0.523598775598299, 0.5", // pi/6
        "0.785398163397448, 0.70710678", // pi/4
        "1.570796326794897, 1.0", // pi/2
        "2.094395102393195, 0.86602540", // 2pi/3
        "2.356194490192345, 0.70710678", // 3pi/4
        "3.141592653589793, 0.0" // pi
    )
    fun tableTest(x: String, expected: String) {
        val cos: MathFunction = mock()
        whenever(cos.calc(bd("1.5707963267948966192313216916397514").subtract(bd(x)))).thenReturn(bd(expected))

        val sin = SinFunction(cos)
        val actual = sin.calc(bd(x))

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-6))
    }
}