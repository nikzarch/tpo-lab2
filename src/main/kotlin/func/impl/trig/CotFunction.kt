package func.impl.trig

import func.MathFunction
import util.divideChecked
import java.math.BigDecimal

class CotFunction(
    private val sin: MathFunction,
    private val cos: MathFunction
) : MathFunction {
    override fun calc(input: BigDecimal): BigDecimal = cos.calc(input).divideChecked(sin.calc(input))
}
