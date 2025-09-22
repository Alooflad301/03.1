fun main(){
    print("Введите количестов строк: ")
    val rows = readln().toInt()
    print("Введите количество столбцов: ")
    val cols = readln().toInt()
    val array = Array(rows){ IntArray(cols) }
    val digits = mutableSetOf<Char>()
    for (i in 0.. rows){
        for (j in 0..cols){
            do {
                print("Введите трёхзначное число[$i;$j]:")
                val input = readln()
                if (input.length != 3 || !input.all { it.isDigit() }){
                    print("Ощибка: введите корретное трёхзначное число!")
                    continue
                }
                array[i][j]=input.toInt()
                digits.addAll(input)
            }while (false)
        }
    }
    for (row in array){
        println(row.joinToString("\t"))
    }
    println("В массиве использовано ${digits.size} различных цифр")
}