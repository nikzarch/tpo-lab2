package func.impl.trig

import func.AbstractFunction
import util.bd
import util.normalizeAngle
import java.math.BigDecimal

class CosFunction(epsilon: BigDecimal = bd("1E-9")) : AbstractFunction(epsilon) {
    private val pi = bd("3.1415926535897932384626433832795029")

    override fun calc(input: BigDecimal): BigDecimal {
        val x = input.normalizeAngle(pi, mc)
        val x2 = x.multiply(x, mc)
        var term = BigDecimal.ONE
        var sum = BigDecimal.ONE
        var n = 1

        while (term.abs().compareTo(epsilon) > 0 && n < 10_000) {
            val denom = bd((2L * n - 1) * (2L * n))
            term = term.multiply(x2, mc).divide(denom, mc).negate()
            sum = sum.add(term, mc)
            n++
        }
        return sum
    }
}
