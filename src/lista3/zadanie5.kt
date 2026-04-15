package lista3

fun main() {
    fun evenPositiveSquare(l: List<Int>): List<Int> {

        val list  = l.filterIndexed { index, i -> (index % 2 != 0) && (i >= 0)  }.map { it * it}

        return list
    }

    println(evenPositiveSquare(listOf(1, 2, 3, 5, -6, -1, -1, 2, 3)))
}