package lista3

import java.security.KeyStore

fun main() {
    fun addToBool(): Map<Int, Boolean> {
        var mapa = mapOf<Int, Boolean>()

        for (i in 1..20) {
            var isEven = false

            if (i % 2 == 0) {
                isEven = true
            }

            mapa += Pair(i, isEven)
        }

        return mapa
    }

    println(addToBool())
}