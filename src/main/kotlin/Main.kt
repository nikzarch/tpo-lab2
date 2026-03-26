import func.impl.log.NatLogFunction
import io.ChartGenerator
import io.CsvExporter
import func.impl.log.LogBaseFunction
import func.impl.trig.*
import system.LeftFunction
import system.RightFunction
import system.SystemFunction
import util.bd
import kotlinx.cli.ArgParser
import kotlinx.cli.ArgType
import kotlinx.cli.default
import java.io.File

fun main(args: Array<String>) {
    val parser = ArgParser("func-system")
    val module by parser.option(ArgType.String, shortName = "m", description = "module name")
        .default("system")
    val from by parser.option(ArgType.String, description = "range start").default("-10")
    val to by parser.option(ArgType.String, description = "range end").default("10")
    val step by parser.option(ArgType.String, description = "range step").default("0.1")
    val outDir by parser.option(ArgType.String, description = "output dir").default("build/out")
    parser.parse(args)

    val epsilon = bd(1E-9)
    val cos = CosFunction(epsilon)
    val sin = SinFunction(cos)
    val sec = SecFunction(cos)
    val csc = CscFunction(sin)
    val tan = TanFunction(sin, cos)
    val cot = CotFunction(sin, cos)
    val ln = NatLogFunction(epsilon)
    val log2 = LogBaseFunction(bd(2), ln)
    val log5 = LogBaseFunction(bd(5), ln)
    val log10 = LogBaseFunction(bd(10), ln)
    val left = LeftFunction(sin, cos, sec, csc, tan, cot)
    val right = RightFunction(log5, log10, log2, ln)
    val system = SystemFunction(left, right)

    val registry = mapOf(
        "cos" to cos,
        "sin" to sin,
        "sec" to sec,
        "csc" to csc,
        "tan" to tan,
        "cot" to cot,
        "ln" to ln,
        "log2" to log2,
        "log5" to log5,
        "log10" to log10,
        "left" to left,
        "right" to right,
        "system" to system
    )

    val selected = registry[module] ?: error("Unknown module: $module")
    val csv = File(outDir, "$module.csv")
    val png = File(outDir, "$module.png")

    CsvExporter().export(selected, bd(from), bd(to), bd(step), csv)
    ChartGenerator().plot(csv, png, module)

    println("CSV: ${csv.absolutePath}")
    println("Chart: ${png.absolutePath}")
}
