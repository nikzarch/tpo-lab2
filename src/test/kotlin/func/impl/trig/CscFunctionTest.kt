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

class CscFunctionTest {

    @ParameterizedTest
    @CsvSource(
        "1.5707963267948966, 1.0, 1.0",
        "0.5235987755982988, 0.5, 2.0",
        "-1.5707963267948966, -1.0, -1.0"
    )
    fun tableTest(x: String, sinValue: String, expected: String) {
        val sin: MathFunction = mock()
        whenever(sin.calc(bd(x))).thenReturn(bd(sinValue))

        val csc = CscFunction(sin)
        val actual = csc.calc(bd(x))

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-6))
    }

    @ParameterizedTest
    @CsvSource(
        "0",
        "3.141592653589793"
    )
    fun zeroTest    (x: String) {
        val sin: MathFunction = mock()
        whenever(sin.calc(bd(x))).thenReturn(bd("0"))

        val csc = CscFunction(sin)

        assertThrows(IllegalArgumentException::class.java) {
            csc.calc(bd(x))
        }
    }
}