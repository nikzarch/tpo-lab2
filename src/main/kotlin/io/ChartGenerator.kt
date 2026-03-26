package io

import org.knowm.xchart.BitmapEncoder
import org.knowm.xchart.XYChartBuilder
import java.io.File

class ChartGenerator {
    fun plot(csv: File, png: File, title: String, delimiter: Char = ';') {
        val xs = mutableListOf<Double>()
        val ys = mutableListOf<Double>()
        csv.readLines().drop(1).forEach { line ->
            val parts = line.split(delimiter)
            if (parts.size >= 2 && parts[1] != "undefined") {
                xs += parts[0].toDouble()
                ys += parts[1].toDouble()
            }
        }
        val chart = XYChartBuilder()
            .width(1200)
            .height(800)
            .title(title)
            .xAxisTitle("x")
            .yAxisTitle("f(x)")
            .build()
        chart.addSeries(title, xs, ys)
        png.parentFile?.mkdirs()
        BitmapEncoder.saveBitmap(chart, png.absolutePath.removeSuffix(".png"), BitmapEncoder.BitmapFormat.PNG)
    }
}
