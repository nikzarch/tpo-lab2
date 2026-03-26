package log

import func.MathFunction
import func.impl.log.LogBaseFunction
import util.approximatelyEqual
import util.bd
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class LogBaseFunctionTest {
    @ParameterizedTest
    @CsvSource(
        "2, 0.6931471805599453, 0.6931471805599453, 1.0",
        "4, 1.3862943611198906, 0.6931471805599453, 2.0",
        "10, 2.302585092994046, 0.6931471805599453, 3.321928094887362"
    )
    fun logBaseFunctionTest(x: String, lnX: String, lnBase: String, expected: String) {
        val ln: MathFunction = mock()
        whenever(ln.calc(bd(x))).thenReturn(bd(lnX))
        whenever(ln.calc(bd(2))).thenReturn(bd(lnBase))

        val log2 = LogBaseFunction(bd(2), ln)
        val actual = log2.calc(bd(x))

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-5))
    }
}
