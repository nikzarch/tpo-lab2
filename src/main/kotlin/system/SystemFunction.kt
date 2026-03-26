package system

import func.MathFunction
import java.math.BigDecimal

class SystemFunction(
    private val leftBranch: MathFunction,
    private val rightBranch: MathFunction
) : MathFunction {
    override fun calc(input: BigDecimal): BigDecimal =
        if (input <= BigDecimal.ZERO) leftBranch.calc(input) else rightBranch.calc(input)
}
