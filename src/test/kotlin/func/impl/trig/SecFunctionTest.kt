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

class SecFunctionTest {

    @ParameterizedTest
    @CsvSource(
        "0, 1.0, 1.0",
        "1.0471975511965976, 0.5, 2.0",
        "3.141592653589793, -1.0, -1.0"
    )
    fun tableTest(x: String, cosValue: String, expected: String) {
        val cos: MathFunction = mock()
        whenever(cos.calc(bd(x))).thenReturn(bd(cosValue))

        val sec = SecFunction(cos)
        val actual = sec.calc(bd(x))

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-6))
    }

    @ParameterizedTest
    @CsvSource(
        "1.5707963267948966",
        "-1.5707963267948966"
    )
    fun zeroCosineTest(x: String) {
        val cos: MathFunction = mock()
        whenever(cos.calc(bd(x))).thenReturn(bd("0"))

        val sec = SecFunction(cos)

        assertThrows(IllegalArgumentException::class.java) {
            sec.calc(bd(x))
        }
    }
}