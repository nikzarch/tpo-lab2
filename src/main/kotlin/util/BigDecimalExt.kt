package util

import java.math.BigDecimal
import java.math.MathContext
import kotlin.math.abs

private val TWO = BigDecimal("2")

fun bd(value: String): BigDecimal = BigDecimal(value, MathContextProvider.mc)
fun bd(value: Int): BigDecimal = BigDecimal(value, MathContextProvider.mc)
fun bd(value: Long): BigDecimal = BigDecimal(value, MathContextProvider.mc)
fun bd(value: Double): BigDecimal = BigDecimal.valueOf(value)

fun BigDecimal.isZero(threshold: BigDecimal = BigDecimal(1E-6)): Boolean = this.abs() <= threshold

fun BigDecimal.divideChecked(other: BigDecimal, mc: MathContext = MathContextProvider.mc): BigDecimal {
    require(!other.isZero())
    return this.divide(other, mc)
}

fun BigDecimal.powInt(exp: Int, mc: MathContext = MathContextProvider.mc): BigDecimal {
    require(exp >= 0)
    if (exp == 0) return BigDecimal.ONE
    var result = BigDecimal.ONE
    repeat(exp) { result = result.multiply(this, mc) }
    return result
}

fun BigDecimal.normalizeAngle(pi: BigDecimal, mc: MathContext = MathContextProvider.mc): BigDecimal {
    val twoPi = pi.multiply(TWO, mc)
    val quotient = this.divide(twoPi, 0, java.math.RoundingMode.DOWN)
    return this.subtract(twoPi.multiply(quotient, mc), mc)
}

fun approximatelyEqual(a: BigDecimal, b: BigDecimal, eps: Double = 1e-1): Boolean {
    return abs(a.subtract(b, MathContextProvider.mc).toDouble()) <= eps
}
