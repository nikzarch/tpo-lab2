package system

import func.MathFunction
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import util.approximatelyEqual
import util.bd

class SystemFunctionTest {

    @ParameterizedTest
    @CsvSource(
        "-1, -12.5",
        "0, 42.0",
        "3, 7.75"
    )
    fun properBranchTest(x: String, expected: String) {
        val left: MathFunction = mock()
        val right: MathFunction = mock()
        val arg = bd(x)

        whenever(left.calc(arg)).thenReturn(bd(expected))
        whenever(right.calc(arg)).thenReturn(bd(expected))

        val system = SystemFunction(left, right)
        val actual = system.calc(arg)

        if (bd(x) <= bd(0)) {
            verify(left).calc(arg)
        } else {
            verify(right).calc(arg)
        }

        assertTrue(approximatelyEqual(actual, bd(expected), 1e-6))
    }
}