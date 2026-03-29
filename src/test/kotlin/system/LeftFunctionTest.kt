package system

import func.MathFunction
import func.impl.trig.CosFunction
import func.impl.trig.CotFunction
import func.impl.trig.CscFunction
import func.impl.trig.SecFunction
import func.impl.trig.SinFunction
import func.impl.trig.TanFunction
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.Mockito.mock
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import util.approximatelyEqual
import util.bd

class LeftFunctionTest {


    private val cos = CosFunction()
    private val sin = SinFunction(cos)
    private val sec = SecFunction(cos)
    private val csc = CscFunction(sin)
    private val tan = TanFunction(sin, cos)
    private val cot = CotFunction(sin, cos)

    private val function = LeftFunction(sin, cos, sec, csc, tan, cot)

    @ParameterizedTest
    @CsvSource(
        "-0.3, -12.0742601885",
        "-0.5, -6.8354019342",
        "-0.7853981633974483, -285.1345968421",
        "-2.0, 29808.77929107",
        "-2.356194490192345, 125.9516913364",
        "-2.8, -9.541756208687",
        "-3.5, -7.2894610996",
        "-4.0, -946.5251689162",
        "-4.4, -612660.575971871",
        "-5.5, 203.2805968924",
        "-6.0, -12.2893784609"
    )
    fun tableTest(x: String, expected: String) {
        val actual = function.calc(bd(x))
        println(actual)
        assertTrue(approximatelyEqual(actual, bd(expected), 1e-3))
    }

    @ParameterizedTest
    @CsvSource(
        "0",
        "-1.5707963267948966",
        "-3.141592653589793",
        "-4.71238898038469",
        "-6.283185307179586"
    )
    fun invalidPointsTest(x: String) {
        assertThrows(IllegalArgumentException::class.java) {
            function.calc(bd(x))
        }
    }

    @ParameterizedTest
    @CsvSource(
        "-0.7853981633974483, -0.70710678, 0.70710678, 1.41421356, -1.41421356, -1.0, -1.0, -285.134589",
        "-0.5235987755982988, -0.5, 0.86602540, 1.15470054, -2.0, -0.57735027, -1.73205080, -7.3740868620",
        "-2.356194490192345, -0.70710678, -0.70710678, -1.41421356, -1.41421356, 1.0, 1.0, 125.9516913364"
    )
    fun tableTestWithMock(
        x: String,
        sinValue: String,
        cosValue: String,
        secValue: String,
        cscValue: String,
        tanValue: String,
        cotValue: String,
        expected: String
    ) {
        val sin: MathFunction = mock()
        val cos: MathFunction = mock()
        val sec: MathFunction = mock()
        val csc: MathFunction = mock()
        val tan: MathFunction = mock()
        val cot: MathFunction = mock()

        val arg = bd(x)

        whenever(sin.calc(arg)).thenReturn(bd(sinValue))
        whenever(cos.calc(arg)).thenReturn(bd(cosValue))
        whenever(sec.calc(arg)).thenReturn(bd(secValue))
        whenever(csc.calc(arg)).thenReturn(bd(cscValue))
        whenever(tan.calc(arg)).thenReturn(bd(tanValue))
        whenever(cot.calc(arg)).thenReturn(bd(cotValue))

        val function = LeftFunction(sin, cos, sec, csc, tan, cot)
        val actual = function.calc(arg)

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-3))
    }
}