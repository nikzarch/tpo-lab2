package func.impl.trig

import func.MathFunction
import util.bd
import java.math.BigDecimal

class SinFunction(private val cos: MathFunction) : MathFunction {
    private val halfPi = bd("1.5707963267948966192313216916397514")

    override fun calc(input: BigDecimal): BigDecimal = cos.calc(halfPi.subtract(input))
}
