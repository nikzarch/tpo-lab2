package integration


import func.impl.log.LogBaseFunction
import func.impl.log.NatLogFunction
import func.impl.trig.*
import system.SystemFunction
import util.bd
import org.junit.jupiter.api.Assertions.assertDoesNotThrow
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.mockito.Mock
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import system.LeftFunction
import system.RightFunction

class SystemIntegrationTest {
    private val epsilon = bd("1E-9")
    private var cos = CosFunction(epsilon)
    private val sin = SinFunction(cos)
    private val sec = SecFunction(cos)
    private val csc = CscFunction(sin)
    private val tan = TanFunction(sin, cos)
    private val cot = CotFunction(sin, cos)
    private val ln = NatLogFunction(epsilon)
    private val log2 = LogBaseFunction(bd(2), ln)
    private val log5 = LogBaseFunction(bd(5), ln)
    private val log10 = LogBaseFunction(bd(10), ln)
    private val system = SystemFunction(
        LeftFunction(sin, cos, sec, csc, tan, cot),
        RightFunction(log5, log10, log2, ln)
    )

    @ParameterizedTest
    @CsvSource("-1", "-2", "0.5", "2")
    fun regularPointsTest(x: String) {
        assertDoesNotThrow { system.calc(bd(x)) }
    }

    @ParameterizedTest
    @CsvSource("0", "1")
    fun wrongPointsTest(x: String) {
        assertThrows(IllegalArgumentException::class.java) { system.calc(bd(x)) }
    }

}
