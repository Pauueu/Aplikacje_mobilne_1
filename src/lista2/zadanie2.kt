package lista2

// Zwraca elementy listy poza pierwszym
val <T> List<T>.tail: List<T>
    get() {
        val listCopy = this.toMutableList()
        listCopy.removeFirst()

        return listCopy
    }

// Zwraca pierwszy element listy
val <T> List<T>.head: T
    get() {
        return this.first()
    }

fun main() {
    val list = listOf<Int>(1, 2, 3, 4, 5)

    println("Tail: " + list.tail)
    println("Head: " + list.head)

}