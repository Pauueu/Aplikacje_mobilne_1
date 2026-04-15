package lista3

fun main() {
    fun perm(l: List<Int>): List<List<Int>> {
        if (l.isEmpty()) return listOf(emptyList())

        return l.flatMap { element ->
            val rest = l - element

            perm(rest).map { listOf(element) + it }

        }
    }

    println(perm(listOf(1, 2, 3)))

}