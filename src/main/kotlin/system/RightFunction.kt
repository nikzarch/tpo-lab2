package system

import func.MathFunction
import util.divideChecked
import util.powInt
import java.math.BigDecimal

class RightFunction(
    private val log5: MathFunction,
    private val log10: MathFunction,
    private val log2: MathFunction,
    private val ln: MathFunction
) : MathFunction {
    override fun calc(input: BigDecimal): BigDecimal {
        val log5x = log5.calc(input)
        val log10x = log10.calc(input)
        val log2x = log2.calc(input)
        val lnx = ln.calc(input)

        return (((log5x.multiply(log10x)).add(log2x)).add(lnx))
            .multiply(log5x)
            .divideChecked(log10x.powInt(3))
    }
}
