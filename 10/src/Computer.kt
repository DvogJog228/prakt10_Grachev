package abstract

import  interfaces.Quality

abstract class Computer(
    val processorName: String,
    val frequencyMHz: Int,
    val ramMB: Int
) : Quality {
    abstract  val description: String

    open fun printInfo() {
        println("$description: Процессор: $processorName, Частота: $frequencyMHz МГц, RAM: $ramMB Мб")
    }
}