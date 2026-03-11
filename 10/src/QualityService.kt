package services

import interfaces.Quality

class QualityService {
    fun printALLQualities(items: List<Quality>)
    {
        println("\n--- Список качества всех объектов ---")
        items.forEachIndexed { index, item ->
            println("Объект ${index + 1}: Качество = ${"%.2f".format(item.getQuality())}")
        }
    }

    fun compareQuality(item1: Quality, item2: Quality) {
        val q1 = item1.getQuality()
        val q2 = item2.getQuality()
        println("\nСравнение:")
        println("   Объект 1: $q1")
        println("   Объект 2: $q2")
        when {
            q1 > q2 -> println("  -> Объект 1 лучше по качеству")
            q1 < q2 -> println("  -> Объект 2 лучше по качеству")
            else -> println("   -> Качество одинаковое")
        }
    }
}