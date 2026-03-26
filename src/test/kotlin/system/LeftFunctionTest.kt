package system

import func.MathFunction
import func.impl.trig.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import util.approximatelyEqual
import util.bd

class LeftFunctionTest {

        @ParameterizedTest
        @CsvSource(
            "-0.25, -16.84337869",
            "-0.5, -6.8354019342",
            "-2.0, 29808.7768223358",
            "-4.3, -43126.6649268",
            "-3.5, -7.289460503",
            "-6.0, -12.289379",
        )
        fun tableTest(x: String, expected: String) {
            val cos = CosFunction()
            val sin = SinFunction(cos)
            val sec = SecFunction(cos)
            val csc = CscFunction(sin)
            val tan = TanFunction(sin, cos)
            val cot = CotFunction(sin, cos)

            val arg = bd(x)
            val function = LeftFunction(sin, cos, sec, csc, tan, cot)
            val actual = function.calc(arg)
            assertTrue(approximatelyEqual(actual, bd(expected)))
        }
    @ParameterizedTest
    @CsvSource(
        "0",
        "-3.141592653589793",
        "-1.5707963267948966",
        "-4.71238898038469",
        "-3.905741466",
        "-5.774623946"
    )
    fun forbiddenPointsTest(x: String) {
        val cos = CosFunction()
        val sin = SinFunction(cos)
        val sec = SecFunction(cos)
        val csc = CscFunction(sin)
        val tan = TanFunction(sin, cos)
        val cot = CotFunction(sin, cos)

        val function = LeftFunction(sin, cos, sec, csc, tan, cot)

        assertThrows(IllegalArgumentException::class.java) {
            function.calc(bd(x))
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["-0.7853981633974483"])
    fun mockedTest(x: String) {
        val sin: MathFunction = mock()
        val cos: MathFunction = mock()
        val sec: MathFunction = mock()
        val csc: MathFunction = mock()
        val tan: MathFunction = mock()
        val cot: MathFunction = mock()

        val arg = bd(x)
        whenever(sin.calc(arg)).thenReturn(bd("-0.70710678"))
        whenever(cos.calc(arg)).thenReturn(bd("0.70710678"))
        whenever(sec.calc(arg)).thenReturn(bd("1.41421356"))
        whenever(csc.calc(arg)).thenReturn(bd("-1.41421356"))
        whenever(tan.calc(arg)).thenReturn(bd("-1.0"))
        whenever(cot.calc(arg)).thenReturn(bd("-1.0"))

        val function = LeftFunction(sin, cos, sec, csc, tan, cot)
        val actual = function.calc(arg)

        assertTrue(approximatelyEqual(actual, bd("-285.1345"), 1e-4))
    }
}