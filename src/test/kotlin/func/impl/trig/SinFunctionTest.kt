package func.impl.trig

import func.MathFunction
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.kotlin.mock
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever
import util.approximatelyEqual
import util.bd

class SinFunctionTest {

    @ParameterizedTest
    @CsvSource(
        "0, 1.5707963267948966192313216916397514, 1.0",
        "1.5707963267948966192313216916397514, 0, 0.0",
        "3.1415926535897932384626433832795029, -1.5707963267948966192313216916397514, -1.0"
    )
    fun tableTest(x: String, cosArg: String, expected: String) {
        val cos: MathFunction = mock()
        whenever(cos.calc(any())).thenReturn(bd(expected))

        val sin = SinFunction(cos)
        val actual = sin.calc(bd(x))

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-6))
    }
}