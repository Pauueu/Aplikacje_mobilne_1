package lista3

fun main() {

    fun srt(l: List<String>): List<Pair<String, List<String>>> {
        return l.filter { it.length % 2 == 0 }.sortedBy { it.first() }.groupBy { it.first().toString() }.toList()
    }

    println(srt(listOf(
        "cherry",
        "blueberry",
        "citrus",
        "apple",
        "apricot",
        "banana",
        "coconut")
    ))
}