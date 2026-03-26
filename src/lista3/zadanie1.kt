package lista3

fun main() {
    fun <T : Comparable<T>>findDuplicates(list: List<T>): List<T> {
        val listOfDuplicates = mutableListOf<T>();
        val set = list.toSet()

        for (i in set) {
            if (list.count { it == i } > 1) {
                listOfDuplicates.add(i)
            }
        }

        return listOfDuplicates.sorted()
    }

    val lst = listOf(0, 1, 1, 1, 4, 4, 4, 9, 3, 3, 3, 3, 3, 3)
    println(findDuplicates(lst))


}