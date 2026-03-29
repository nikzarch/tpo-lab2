package func.impl.trig

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import util.approximatelyEqual
import util.bd

class CosFunctionTest {

    private val cos = CosFunction()

    @ParameterizedTest
    @CsvSource(
        "-3.141592653589793, -1.0", // -pi
        "-2.356194490192345, -0.70710678", // -3pi/4
        "-2.094395102393195, -0.5", // -2pi/3
        "-1.570796326794897, 0.0", // -pi/2
        "-0.785398163397448, 0.70710678", // -pi/4
        "-0.523598775598299, 0.86602540", //-pi/6
        "0, 1.0",
        "0.523598775598299, 0.86602540", // pi/6
        "0.785398163397448, 0.70710678", // pi/4
        "1.570796326794897, 0.0", // pi/2
        "2.094395102393195, -0.5", // 2pi/3
        "2.356194490192345, -0.70710678", // 3pi/4
        "3.141592653589793, -1.0" // pi
    )
    fun tableTest(x: String, expected: String) {
        val actual = cos.calc(bd(x))
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-5))
    }
}