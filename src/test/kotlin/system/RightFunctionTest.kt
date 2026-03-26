package system

import func.MathFunction
import func.impl.log.LogBaseFunction
import func.impl.log.NatLogFunction
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import util.approximatelyEqual
import util.bd

class RightFunctionTest {

    @ParameterizedTest
    @CsvSource(
        "0.1, -6.00002",
        "0.62605, -37.51667",
        "7.3, 11.36763"
    )
    fun tableTest(x: String, expected: String){
        val ln = NatLogFunction()
        val log5 = LogBaseFunction(bd(5),ln)
        val log10 = LogBaseFunction(bd(10),ln)
        val log2 = LogBaseFunction(bd(2),ln)

        val arg = bd(x)
        val function = RightFunction(log5,log10,log2,ln)
        val actual = function.calc(arg)
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-4))
    }

    @ParameterizedTest
    @ValueSource(strings = ["2"])
    fun tableStubsTest(x: String) {
        val log5: MathFunction = mock()
        val log10: MathFunction = mock()
        val log2: MathFunction = mock()
        val ln: MathFunction = mock()

        val arg = bd(x)
        whenever(log5.calc(arg)).thenReturn(bd("0.430676558"))
        whenever(log10.calc(arg)).thenReturn(bd("0.301029996"))
        whenever(log2.calc(arg)).thenReturn(bd("1.0"))
        whenever(ln.calc(arg)).thenReturn(bd("0.693147181"))

        val function = RightFunction(log5, log10, log2, ln)
        val actual = function.calc(arg)

        assertTrue(approximatelyEqual(actual, bd("28.7779"), 1e-4))
    }
}