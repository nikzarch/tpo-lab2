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
import java.lang.IllegalArgumentException

class CotFunctionTest {

    @ParameterizedTest
    @CsvSource(
        "0.7853981633974483, 0.70710678, 0.70710678, 1.0",
        "1.1071487177940904, 0.89442719, 0.44721359, 0.5",
        "-0.7853981633974483, -0.70710678, 0.70710678, -1.0"
    )
    fun tableTest(
        x: String,
        sinValue: String,
        cosValue: String,
        expected: String
    ) {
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
        "0, 0.0, 1.0"
    )
    fun sineZeroTest(x: String, sinValue: String, cosValue: String) {
        val sin: MathFunction = mock()
        val cos: MathFunction = mock()

        whenever(sin.calc(bd(x))).thenReturn(bd(sinValue))
        whenever(cos.calc(bd(x))).thenReturn(bd(cosValue))

        val cot = CotFunction(sin, cos)

        assertThrows(IllegalArgumentException::class.java) {
            cot.calc(bd(x))
        }
    }
}