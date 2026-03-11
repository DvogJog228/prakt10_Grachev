package  models

import abstract.Computer

class InheritedComputer(
    processorName: String,
    frequencyMHz: Int,
    ramMB: Int,
    val inventoryGB: Int
) : Computer(processorName, frequencyMHz, ramMB) {

    override val description = "Компьютер с инвентарем"

    private  fun baseQuality(): Double{
        return  0.1 * frequencyMHz + ramMB
    }

    override  fun getQuality(): Double {
        return baseQuality() + 0.5 * inventoryGB
    }

    override fun printInfo() {
        super.printInfo()
        println("   Инвентарь (P): $inventoryGB Гб")
        println("   Качество (QP): ${"%.2f".format(getQuality())}")
    }
}