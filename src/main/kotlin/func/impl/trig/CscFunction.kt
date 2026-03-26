package func.impl.trig

import func.MathFunction
import util.divideChecked
import java.math.BigDecimal

class CscFunction(private val sin: MathFunction) : MathFunction {
    override fun calc(input: BigDecimal): BigDecimal = BigDecimal.ONE.divideChecked(sin.calc(input)) // csc(x) = 1 / sin(x)
}
