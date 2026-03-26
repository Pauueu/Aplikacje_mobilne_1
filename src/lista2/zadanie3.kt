package lista2

fun main() {
    fun <A> isSorted(lst: List<A>, order: (A, A) -> Boolean): Boolean {
        if (lst.size <= 1) {
            return true
        }

        for (i in 0..< lst.size-1) {
            if (!order(lst[i], lst[i+1])) {
                return false
            }
        }

        return true
    }

    println(isSorted(listOf(1, 2, 3, 4), {i: Int, j: Int -> i < j}))
    println(isSorted(listOf(1, 5, 3, 4), {i: Int, j: Int -> i < j}))
    println(isSorted(listOf("ahyyhh", "bkjn", "cnn", "duu"), {i: String, j: String -> i.first() < j.first()}))
}