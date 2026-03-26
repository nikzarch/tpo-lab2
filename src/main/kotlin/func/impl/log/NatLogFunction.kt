package func.impl.log

import func.AbstractFunction
import util.bd
import util.divideChecked
import util.isZero
import java.math.BigDecimal

class NatLogFunction(epsilon: BigDecimal = bd(1E-9)) : AbstractFunction(epsilon) {
    override fun calc(input: BigDecimal): BigDecimal {
        require(input > epsilon) { "x must be > 0" }
        if (input == BigDecimal.ONE) return BigDecimal.ZERO

        var x = input
        var k = 0
        val two = bd(2) // ln(input) = ln(x * 2^k) = ln(x) + k*ln(2)
        while (x > two) {
            x = x.divide(two, mc)
            k++
        }
        while (x < bd("0.5")) {
            x = x.multiply(two, mc)
            k--
        }

        val z = x.subtract(BigDecimal.ONE, mc).divideChecked(x.add(BigDecimal.ONE, mc), mc)
        val z2 = z.multiply(z, mc)
        var term = z
        var sum = BigDecimal.ZERO
        var n = 1

        while (!term.isZero(epsilon) && n < 100_000) {
            sum = sum.add(term.divide(bd(n), mc), mc)
            term = term.multiply(z2, mc)
            n += 2

        }

        val ln2 = ln2()
        return sum.multiply(two, mc).add(ln2.multiply(bd(k), mc), mc)
    }

    private fun ln2(): BigDecimal {
        val z = bd(1).divide(bd(3), mc)
        val z2 = z.multiply(z, mc)
        var term = z
        var sum = BigDecimal.ZERO
        var n = 1
        while (!term.isZero(epsilon)) {
            sum = sum.add(term.divide(bd(n), mc), mc)
            term = term.multiply(z2, mc)
            n += 2
        }
        return sum.multiply(bd(2), mc)
    }
}
