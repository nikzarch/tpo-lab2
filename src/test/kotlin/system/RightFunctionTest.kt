package system

import func.MathFunction
import func.impl.log.LogBaseFunction
import func.impl.log.NatLogFunction
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import util.approximatelyEqual
import util.bd

class RightFunctionTest {

    private val ln = NatLogFunction()
    private val log2 = LogBaseFunction(bd("2"), ln)
    private val log5 = LogBaseFunction(bd("5"), ln)
    private val log10 = LogBaseFunction(bd("10"), ln)

    private val function = RightFunction(log5, log10, log2, ln)

    @ParameterizedTest
    @CsvSource(
        "0.2, -9.4656173646",
        "0.5, -24.6842521335",
        "0.8, -80.9875066392",
        "2, 28.7779229612",
        "5, 13.5592881923",
        "10, 10.0936945823"
    )
    fun tableTest(x: String, expected: String) {
        val actual = function.calc(bd(x))
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-3))
    }

    @ParameterizedTest
    @CsvSource(
        "1"
    )
    fun invalidPointsTest(x: String) {
        assertThrows(IllegalArgumentException::class.java) {
            function.calc(bd(x))
        }
    }
    @ParameterizedTest
    @CsvSource(
        "0.5, -0.430676558, -0.301029996, -1.0, -0.693147181, -24.6842521335",
        "2, 0.430676558, 0.301029996, 1.0, 0.693147181, 28.7779229612",
        "5, 1.0, 0.698970004, 2.321928095, 1.609437912, 13.5592881923",
        "10, 1.430676558, 1.0, 3.321928095, 2.302585093, 10.0936945823"
    )
    fun tableTestWithMock(
        x: String,
        log5Value: String,
        log10Value: String,
        log2Value: String,
        lnValue: String,
        expected: String
    ) {
        val log5: MathFunction = mock()
        val log10: MathFunction = mock()
        val log2: MathFunction = mock()
        val ln: MathFunction = mock()

        val arg = bd(x)

        whenever(log5.calc(arg)).thenReturn(bd(log5Value))
        whenever(log10.calc(arg)).thenReturn(bd(log10Value))
        whenever(log2.calc(arg)).thenReturn(bd(log2Value))
        whenever(ln.calc(arg)).thenReturn(bd(lnValue))

        val function = RightFunction(log5, log10, log2, ln)
        val actual = function.calc(arg)

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-3))
    }
}