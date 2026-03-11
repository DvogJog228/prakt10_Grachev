import abstract.Computer
import models.BaseComputer
import models.InheritedComputer
import services.QualityService
import utils.readInt
import utils.readString

fun main() {
    println("=== Демонстрация работы программы (Вариант 1: Компьютер) ===")
    println("Программа позволяет создать объекты базового класса и класса-потомка\n")

    val baseComputers = mutableListOf<BaseComputer>()
    val inheritedComputers = mutableListOf<InheritedComputer>()

    // Ввод базовых компьютеров
    println("--- Ввод базовых компьютеров (минимум 3) ---")
    var baseCount = 0
    while (baseCount < 3) {
        println("\nВведите данные для базового компьютера №${baseCount + 1}:")

        val processor = readString("Название процессора: ")
        val frequency = readInt("Тактовая частота (МГц): ")
        val ram = readInt("Объем оперативной памяти (Мб): ")

        baseComputers.add(BaseComputer(processor, frequency, ram))
        baseCount++
    }

    // Ввод компьютеров-потомков
    println("\n--- Ввод компьютеров с инвентарем (минимум 3) ---")
    var inheritedCount = 0
    while (inheritedCount < 3) {
        println("\nВведите данные для компьютера с инвентарем №${inheritedCount + 1}:")

        val processor = readString("Название процессора: ")
        val frequency = readInt("Тактовая частота (МГц): ")
        val ram = readInt("Объем оперативной памяти (Мб): ")
        val inventory = readInt("Объем инвентаря (Гб): ")

        inheritedComputers.add(InheritedComputer(processor, frequency, ram, inventory))
        inheritedCount++
    }

    // Вывод информации
    println("\n" + "=".repeat(50))
    println("ИНФОРМАЦИЯ ОБ ОБЪЕКТАХ")
    println("=".repeat(50))

    println("\n--- Базовые компьютеры ---")
    baseComputers.forEachIndexed { index, computer ->
        println("\n${index + 1}. ${computer.processorName}")
        computer.printInfo()
    }

    println("\n--- Компьютеры с инвентарем ---")
    inheritedComputers.forEachIndexed { index, computer ->
        println("\n${index + 1}. ${computer.processorName}")
        computer.printInfo()
    }

    // Демонстрация работы QualityService
    val service = QualityService()
    val allComputers: List<Computer> = baseComputers + inheritedComputers

    service.printALLQualities(allComputers)

    if (baseComputers.isNotEmpty() && inheritedComputers.isNotEmpty()) {
        service.compareQuality(baseComputers[0], inheritedComputers[0])
    }

    println("\n=== Программа завершена ===")
}