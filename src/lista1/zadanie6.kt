package lista1

fun main() {

    fun isPrime(n: Int): Boolean{
        var bool = false

        for (i in 2..< n){
            if(n % i == 0){
                bool = false
                break
            }

            else{
                bool = true
            }
        }

        return bool
    }


    val number: Int = 17
    println(isPrime(number))

}