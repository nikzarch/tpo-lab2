package func.impl.log

import func.MathFunction
import util.divideChecked
import java.math.BigDecimal

class LogBaseFunction(
    private val base: BigDecimal,
    private val ln: MathFunction
) : MathFunction {
    init {
        require(base > BigDecimal.ZERO && base != BigDecimal.ONE) { "Invalid logarithm base: $base" }
    }

    override fun calc(input: BigDecimal): BigDecimal = ln.calc(input).divideChecked(ln.calc(base))
}
