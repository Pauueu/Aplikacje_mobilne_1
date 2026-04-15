package lista3

fun main() {
    fun suma(a: List<Int>): Int {
        val suma = a.filter { it > 0 }.reduce { acc, i -> acc + i }
        return suma
    }

    val lista = listOf( 1, -4, 12, 0, -3, 29, -150)

    println(suma(lista))
}
