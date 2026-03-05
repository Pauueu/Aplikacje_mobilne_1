
fun foo(num: Int) {
    if (num % 3 == 0 && num % 5 == 0){
        println("trzypiec")
    }

    else if (num % 3 == 0){
        println("trzy")
    }

    else if (num % 5 == 0){
        println("piec")
    }
}

val num: Int = 15

foo(num)

