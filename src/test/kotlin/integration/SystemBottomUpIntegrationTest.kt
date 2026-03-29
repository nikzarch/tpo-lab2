package integration

import func.MathFunction
import func.impl.log.LogBaseFunction
import func.impl.log.NatLogFunction
import func.impl.trig.CosFunction
import func.impl.trig.CotFunction
import func.impl.trig.CscFunction
import func.impl.trig.SecFunction
import func.impl.trig.SinFunction
import func.impl.trig.TanFunction
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import system.LeftFunction
import system.RightFunction
import system.SystemFunction
import util.approximatelyEqual
import util.bd

class SystemBottomUpIntegrationTest {

    private val epsilon = bd("1E-9")

    private val leftArg = bd("-0.7853981633974483")
    private val rightArg = bd("2")

    private val leftExpected = bd("-285.134589")
    private val rightExpected = bd("10.1585163")
    private val rightExpectedLogReal = bd("28.7779228")

    private fun mockSin(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(leftArg)).thenReturn(bd("-0.70710678"))
        return f
    }

    private fun mockCos(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(leftArg)).thenReturn(bd("0.70710678"))
        return f
    }

    private fun mockSec(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(leftArg)).thenReturn(bd("1.41421356"))
        return f
    }

    private fun mockCsc(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(leftArg)).thenReturn(bd("-1.41421356"))
        return f
    }

    private fun mockTan(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(leftArg)).thenReturn(bd("-1.0"))
        return f
    }

    private fun mockCot(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(leftArg)).thenReturn(bd("-1.0"))
        return f
    }

    private fun mockLn(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(rightArg)).thenReturn(bd("0.693147181"))
        return f
    }

    private fun mockLog2(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(rightArg)).thenReturn(bd("1.0"))
        return f
    }

    private fun mockLog5(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(rightArg)).thenReturn(bd("0.430676558"))
        return f
    }

    private fun mockLog10(): MathFunction {
        val f: MathFunction = mock()
        whenever(f.calc(rightArg)).thenReturn(bd("0.301029996"))
        return f
    }

    @Test
    fun level1_cosReal_only() {
        val cos = CosFunction(epsilon)

        val system = SystemFunction(
            LeftFunction(mockSin(), cos, mockSec(), mockCsc(), mockTan(), mockCot()),
            RightFunction(mockLog5(), mockLog10(), mockLog2(), mockLn())
        )

        val actual = system.calc(leftArg)
        assertTrue(approximatelyEqual(actual, leftExpected, 1e-4))
    }

    @Test
    fun level2_sinReal() {
        val cos = CosFunction(epsilon)
        val sin = SinFunction(cos)

        val system = SystemFunction(
            LeftFunction(sin, cos, mockSec(), mockCsc(), mockTan(), mockCot()),
            RightFunction(mockLog5(), mockLog10(), mockLog2(), mockLn())
        )

        val actual = system.calc(leftArg)
        assertTrue(approximatelyEqual(actual, leftExpected, 1e-4))
    }

    @Test
    fun level3_secReal() {
        val cos = CosFunction(epsilon)
        val sin = SinFunction(cos)
        val sec = SecFunction(cos)

        val system = SystemFunction(
            LeftFunction(sin, cos, sec, mockCsc(), mockTan(), mockCot()),
            RightFunction(mockLog5(), mockLog10(), mockLog2(), mockLn())
        )

        val actual = system.calc(leftArg)
        assertTrue(approximatelyEqual(actual, leftExpected, 1e-4))
    }

    @Test
    fun level4_cscReal() {
        val cos = CosFunction(epsilon)
        val sin = SinFunction(cos)
        val sec = SecFunction(cos)
        val csc = CscFunction(sin)

        val system = SystemFunction(
            LeftFunction(sin, cos, sec, csc, mockTan(), mockCot()),
            RightFunction(mockLog5(), mockLog10(), mockLog2(), mockLn())
        )

        val actual = system.calc(leftArg)
        assertTrue(approximatelyEqual(actual, leftExpected, 1e-4))
    }

    @Test
    fun level5_tanReal() {
        val cos = CosFunction(epsilon)
        val sin = SinFunction(cos)
        val sec = SecFunction(cos)
        val csc = CscFunction(sin)
        val tan = TanFunction(sin, cos)

        val system = SystemFunction(
            LeftFunction(sin, cos, sec, csc, tan, mockCot()),
            RightFunction(mockLog5(), mockLog10(), mockLog2(), mockLn())
        )

        val actual = system.calc(leftArg)
        assertTrue(approximatelyEqual(actual, leftExpected, 1e-3))
    }

    @Test
    fun level6_cotReal_leftBranchFullyIntegrated() {
        val cos = CosFunction(epsilon)
        val sin = SinFunction(cos)
        val sec = SecFunction(cos)
        val csc = CscFunction(sin)
        val tan = TanFunction(sin, cos)
        val cot = CotFunction(sin, cos)

        val system = SystemFunction(
            LeftFunction(sin, cos, sec, csc, tan, cot),
            RightFunction(mockLog5(), mockLog10(), mockLog2(), mockLn())
        )

        val actual = system.calc(leftArg)
        assertTrue(approximatelyEqual(actual, leftExpected, 1e-3))
    }

    @Test
    fun level7_lnReal() {
        val cos = CosFunction(epsilon)
        val sin = SinFunction(cos)
        val sec = SecFunction(cos)
        val csc = CscFunction(sin)
        val tan = TanFunction(sin, cos)
        val cot = CotFunction(sin, cos)

        val ln = NatLogFunction(epsilon)

        val system = SystemFunction(
            LeftFunction(sin, cos, sec, csc, tan, cot),
            RightFunction(mockLog5(), mockLog10(), mockLog2(), ln)
        )

        val actual = system.calc(rightArg)
        println(actual.toString() + " " + rightExpected.toString())
        assertTrue(approximatelyEqual(actual, rightExpectedLogReal))
    }

    @Test
    fun level8_log2Real() {
        val cos = CosFunction(epsilon)
        val sin = SinFunction(cos)
        val sec = SecFunction(cos)
        val csc = CscFunction(sin)
        val tan = TanFunction(sin, cos)
        val cot = CotFunction(sin, cos)

        val ln = NatLogFunction(epsilon)
        val log2 = LogBaseFunction(bd("2"), ln)

        val system = SystemFunction(
            LeftFunction(sin, cos, sec, csc, tan, cot),
            RightFunction(mockLog5(), mockLog10(), log2, ln)
        )

        val actual = system.calc(rightArg)
        assertTrue(approximatelyEqual(actual, rightExpectedLogReal, 1e-4))
    }

    @Test
    fun level9_log5Real() {
        val cos = CosFunction(epsilon)
        val sin = SinFunction(cos)
        val sec = SecFunction(cos)
        val csc = CscFunction(sin)
        val tan = TanFunction(sin, cos)
        val cot = CotFunction(sin, cos)

        val ln = NatLogFunction(epsilon)
        val log2 = LogBaseFunction(bd("2"), ln)
        val log5 = LogBaseFunction(bd("5"), ln)

        val system = SystemFunction(
            LeftFunction(sin, cos, sec, csc, tan, cot),
            RightFunction(log5, mockLog10(), log2, ln)
        )

        val actual = system.calc(rightArg)
        assertTrue(approximatelyEqual(actual, rightExpectedLogReal, 1e-4))
    }

    @Test
    fun level10_fullSystemReal() {
        val cos = CosFunction(epsilon)
        val sin = SinFunction(cos)
        val sec = SecFunction(cos)
        val csc = CscFunction(sin)
        val tan = TanFunction(sin, cos)
        val cot = CotFunction(sin, cos)

        val ln = NatLogFunction(epsilon)
        val log2 = LogBaseFunction(bd("2"), ln)
        val log5 = LogBaseFunction(bd("5"), ln)
        val log10 = LogBaseFunction(bd("10"), ln)

        val system = SystemFunction(
            LeftFunction(sin, cos, sec, csc, tan, cot),
            RightFunction(log5, log10, log2, ln)
        )

        val leftActual = system.calc(leftArg)
        val rightActual = system.calc(rightArg)

        assertTrue(approximatelyEqual(leftActual, leftExpected, 1e-3))
        assertTrue(approximatelyEqual(rightActual, rightExpectedLogReal, 1e-3))
    }
}