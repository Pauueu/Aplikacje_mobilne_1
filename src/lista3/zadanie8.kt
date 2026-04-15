package lista3

fun main() {
    fun convert (name: String): Long {
        val mapOfNumbers = mapOf(2 to "ABC", 3 to "DEF", 4 to "GHI", 5 to "JKL", 6 to "MNO", 7 to "PQRS", 8 to "TUV", 9 to "WXYZ")

        val number = name.map { l ->
            var  value = ""
            var key = 0

            for (e in mapOfNumbers.entries) {
                if (l.uppercaseChar() in e.value) {
                    value = e.value
                    key = e.key
                }
            }

            var multiply = value.indexOf(l.uppercaseChar())
            var result = ""

            for (i in 0..multiply) {
                result += key.toString()
            }

            result
        }.joinToString("")

        return number.toLong()
    }

    val word = "franek"
    println(convert(word))
}