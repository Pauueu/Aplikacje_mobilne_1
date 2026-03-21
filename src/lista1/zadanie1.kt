package lista1

fun main() {
    //  Jeżeli liczba jest podzielna przez:
    //  3 - funkcja drukuje "trzy"
    //  5 - funkcja drukuje "piec"
    //  3 i 5 - funkcja drukuje "trzypiec"
    //  W każdym innym przypadku funkcja drukuje wartość liczbową


fun foo(num: Int): String {
    if (num % 3 == 0 && num % 5 == 0){
        return("trzypiec")
    }

    else if (num % 3 == 0){
        return("trzy")
    }

    else if (num % 5 == 0){
        return("piec")
    }

    return(num.toString())
}

val num: Int = 15

println(foo(num))


}