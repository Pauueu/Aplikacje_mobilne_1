package lista1

import kotlin.math.pow

fun main() {

    fun checkArmstrong(n: Int): Boolean{
        val str = n.toString()
        val len = str.length

        var sum = 0

        for (i in str){
            val x = i.digitToInt()

            sum += x.toDouble().pow(len).toInt()
        }

        if (sum == n){
            return true
        }

        else {
            return false
        }
    }

    val number: Int = 153
    checkArmstrong(number)

}