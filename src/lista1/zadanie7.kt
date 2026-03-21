package lista1

fun main() {

    fun sumEven(n: Int): Int{
        var sum = 0

        for (i in 1..n){
            sum += i
        }

        return sum
    }

    val n: Int = 10
    println(sumEven(n))
}