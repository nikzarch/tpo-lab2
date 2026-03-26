package integration

import func.impl.log.LogBaseFunction
import func.impl.log.NatLogFunction
import func.impl.trig.CosFunction
import func.impl.trig.SinFunction
import func.impl.trig.TanFunction
import util.approximatelyEqual
import util.bd
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class AccuracyTest {
    private val cos = CosFunction(bd("1E-9"))
    private val sin = SinFunction(cos)
    private val tan = TanFunction(sin, cos)
    private val ln = NatLogFunction(bd("1E-9"))
    private val log10 = LogBaseFunction(bd(10), ln)

    @ParameterizedTest
    @CsvSource(
        "0, 1.0",
        "1.0471975512, 0.5",
        "3.1415926536, -1.0"
    )
    fun cosAccuracyTest(x: String, expected: String) {
        assertTrue(approximatelyEqual(cos.calc(bd(x)), bd(expected), 1e-6))
    }

    @ParameterizedTest
    @CsvSource(
        "0, 0.0",
        "0.5235987756, 0.5",
        "1.5707963267, 1.0"
    )
    fun sinAccuracyTest(x: String, expected: String) {
        assertTrue(approximatelyEqual(sin.calc(bd(x)), bd(expected), 1e-6))
    }

    @ParameterizedTest
    @CsvSource(
        "0.7853981634, 1.0",
        "0.4636476090, 0.5"
    )
    fun tanAccuracyTest(x: String, expected: String) {
        assertTrue(approximatelyEqual(tan.calc(bd(x)), bd(expected), 1e-5))
    }

    @ParameterizedTest
    @CsvSource(
        "1, 0.0",
        "2.7182818285, 1.0",
        "10, 1.0"
    )
    fun logAccuracyTest(x: String, expected: String) {
        val actual = if (x == "10") log10.calc(bd(x)) else ln.calc(bd(x))
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-5))
    }
}
