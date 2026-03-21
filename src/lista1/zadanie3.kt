package lista1

fun main() {
    // Funkcja drukuje trójkąt paskala

    fun printPascal(height: Int){

        var n = 1

        var row1 = emptyArray<Int>()


        for (i in 0..< height){

            var row2 = emptyArray<Int>()

            for (j in 0..<n){
                if (j == 0 || j == n-1){
                    row2 += 1
                }

                else{
                    row2 += row1[j-1] + row1[j]
                }
            }

            for (l in 0..height-i){
                print(" ")
            }

            for (k in row2){
                print("$k ")
            }

            println()

            n++
            row1 = row2
        }
    }

    val height: Int = 9
    printPascal(height)
}