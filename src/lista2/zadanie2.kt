package lista2

fun main() {

    // Funkcja zwracająca eszystkie elementy listy poza pierwszym
    fun <T> tail(l: List<T> ): List<T>{
        var newList = emptyList<T>()

        for (i in 0..<l.size) {
            if(i == 0) {
                continue
            }

            newList += l[i]
        }

        return newList
    }

    // Funkcja pierwszy element listy
    fun <T> head(l: List<T> ): T{
        return l[0]
    }

    val list = listOf(1, 2, 3)
    println(tail(list))
    println(head(list))
}