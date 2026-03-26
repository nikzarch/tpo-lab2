package func.impl.trig

import func.MathFunction
import util.divideChecked
import java.math.BigDecimal

class SecFunction(private val cos: MathFunction) : MathFunction {
    override fun calc(input: BigDecimal): BigDecimal = BigDecimal.ONE.divideChecked(cos.calc(input)) // sec(x)= 1 / cos(x)
}
