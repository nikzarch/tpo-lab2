package func

import util.MathContextProvider
import java.math.BigDecimal
import java.math.MathContext

abstract class AbstractFunction(
    protected val epsilon: BigDecimal,
    protected val mc: MathContext = MathContextProvider.mc
) : MathFunction
