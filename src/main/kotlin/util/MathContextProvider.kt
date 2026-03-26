package util

import java.math.MathContext
import java.math.RoundingMode

object MathContextProvider {
    val mc: MathContext = MathContext(9, RoundingMode.HALF_UP)
}
