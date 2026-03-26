package func.impl.trig

import func.MathFunction
import util.divideChecked
import java.math.BigDecimal

class TanFunction(
    private val sin: MathFunction,
    private val cos: MathFunction
) : MathFunction {
    override fun calc(input: BigDecimal): BigDecimal = sin.calc(input).divideChecked(cos.calc(input))
}
