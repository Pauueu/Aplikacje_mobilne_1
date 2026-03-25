package lista2

fun main() {
    fun check(N: Int, List:List<Int>): Int {
        for (i in N..< List.size) {
            val target = List[i]
            val preambule = List.subList(i-N, i)
            var conditionFound = false

            for (j in 0..< preambule.size) {
                for (k in j+1..< preambule.size) {
                    if (preambule[j] + preambule[k] == target) {
                        conditionFound = true
                    }
                }
            }

            if (!conditionFound) {
                return target
            }
        }

        return -1
    }

    val lista1 = listOf(1, 2, 3, 4, 5, 6)
    println(check(2, lista1))
}