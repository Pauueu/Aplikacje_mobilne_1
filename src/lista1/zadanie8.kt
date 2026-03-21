package lista1

fun main() {

    fun countVowels(word: String): Int {
        val vowels = "aeiouyAEIOUY"
        var sum = 0

        for (char in word) {
            if(char in vowels){
                sum++
            }
        }

        return sum
    }


    val word = "Programowanie"
    println(countVowels(word))

}