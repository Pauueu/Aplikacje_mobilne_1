package lista3

fun main() {
    fun countElements(l: List<List<String>>): Map<String, Int> {
        val map = l.flatten().groupingBy { it }.eachCount()
        return map
    }

    println(countElements(listOf(listOf("a", "b", "c"), listOf("c", "d", "f"), listOf("d", "f", "g"))))
}