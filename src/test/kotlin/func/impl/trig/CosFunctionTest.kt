package func.impl.trig

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import util.approximatelyEqual
import util.bd

class CosFunctionTest {

    private val cos = CosFunction(bd("1E-9"))

    @ParameterizedTest
    @CsvSource(
        "0, 1.0",
        "1.0471975511965976, 0.5",
        "1.5707963267948966, 0.0",
        "3.141592653589793, -1.0",
        "6.283185307179586, 1.0"
    )
    fun tableTest(x: String, expected: String) {
        val actual = cos.calc(bd(x))
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-6))
    }

    @ParameterizedTest
    @CsvSource(
        "0.7853981633974483, -0.7853981633974483",
        "1.2, -1.2",
        "2.8, -2.8"
    )
    fun evenFunctionTest(x1: String, x2: String) {
        val actual1 = cos.calc(bd(x1))
        val actual2 = cos.calc(bd(x2))
        assertTrue(approximatelyEqual(actual1, actual2, 1e-6))
    }

    @ParameterizedTest
    @CsvSource(
        "0, 6.283185307179586",
        "1.0471975511965976, 7.330382858376184",
        "-1.5707963267948966, 4.712388980384689"
    )
    fun periodicTest(x1: String, x2: String) {
        val actual1 = cos.calc(bd(x1))
        val actual2 = cos.calc(bd(x2))
        assertTrue(approximatelyEqual(actual1, actual2, 1e-6))
    }
}