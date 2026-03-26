package lista2

fun main() {
    fun safeParseAndClassify(input: String?): String {
        if (input.isNullOrEmpty()){
            return "BRAK_DANYCH"
        }

        val num = input.toIntOrNull()

        if (num == null){
            return "Zły format liczby"
        }

        else if (num % 2 ==0) {
            return "PARZYSTA"
        }

        else {
            return "NIEPARZYSTA"
        }
    }


}