package models

import  abstract.Computer

class BaseComputer(
    processorName: String,
    frequencyMHz: Int,
    ramMB: Int
) : Computer(processorName, frequencyMHz, ramMB) {

    override val description = "Базовый компьютер"

    override fun getQuality(): Double {
        return  0.1 * frequencyMHz + ramMB
    }

    override fun printInfo() {
        super.printInfo()
        println("   Качество (Q): ${"%.2f". format(getQuality())}")
    }
}