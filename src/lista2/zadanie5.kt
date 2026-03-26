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

    println(check(5, listOf(35, 25, 15, 25, 47, 40, 62, 55, 65, 95, 102, 117, 150, 182, 127, 219, 299, 277, 309, 576)))
}