package lista1

fun main() {
    //  sprawdza, czy podane przez użytkownika słowo jest palindromem

    fun isPalindrome(word: String): Boolean{
        val len = word.length

        var pal = false

        for (i in 0..<len/2){
            if (word[i] == word[(len - 1) - i]){
                pal = true
            }

            else {
                pal = false
                break
            }
        }

        return(pal)
    }

    val word = "abba"
    println(isPalindrome(word))
}