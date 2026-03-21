package lista1

fun main() {
    // Program, który sprawdzi czy podana liczba jest liczbą doskonałą, obfitą lub niedomiarową, na podstawie jej sumy alikwotowej.

    fun isPerfect(n: Int){
        var sum = 0
        for (i in 1..n-1) {
            if (n % i == 0){
                sum += i
            }
        }

        when{
            sum == n -> println("perfect")
            sum < n -> println("deficient")
            sum > n -> println("abundant")
        }
    }

    var number: Int = 28
    isPerfect(number)

    number = 12
    isPerfect(number)

    number = 8
    isPerfect(number)

}