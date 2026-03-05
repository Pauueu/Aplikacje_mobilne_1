fun isPalindrome(word: String){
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

    println(pal)
}

val word = "abba"
isPalindrome(word)
