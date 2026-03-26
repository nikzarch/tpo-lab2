package system

import func.MathFunction
import util.divideChecked
import util.powInt
import java.math.BigDecimal

class LeftFunction(
    private val sin: MathFunction,
    private val cos: MathFunction,
    private val sec: MathFunction,
    private val csc: MathFunction,
    private val tan: MathFunction,
    private val cot: MathFunction
) : MathFunction {
    override fun calc(input: BigDecimal): BigDecimal {
        val sinX = sin.calc(input)
        val cosX = cos.calc(input)
        val secX = sec.calc(input)
        val cscX = csc.calc(input)
        val tanX = tan.calc(input)
        val cotX = cot.calc(input)

        val firstNumerator = ((sinX.subtract(sinX)).divideChecked(sinX)).subtract(secX)
        val firstRaised = firstNumerator.powInt(3).powInt(3)
        val second = firstRaised.add(cosX).divideChecked(cscX)
        val third = second.powInt(2).multiply(secX).multiply(
            secX.divideChecked(
                ((tanX.add(tanX)).subtract(tanX.subtract(tanX.powInt(3).powInt(3))))
                    .add(tanX.powInt(2).subtract(cosX))
            )
        )

        val fourth = ((tanX.multiply(sinX)).divideChecked(secX)).subtract(cotX.multiply(secX)).powInt(2)
        return third.subtract(fourth)
    }
}
