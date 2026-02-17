fun main(){
    try {
        println("Введи k: ")
        var k = readln().toInt()
        println("Введи l: ")
        var l = readln().toInt()
        println("Введи n: ")
        var n = readln().toInt()
        println("Введи m: ")
        var m = readln().toInt()
        when{
            k == 0-> println("Делитель не может быть нулём!")
            l % k == 0 && n % k == 0 && m % k == 0 -> println("$k является делителем")
        else -> println("$k не является делителем!")
        }
    }
    catch (e: NumberFormatException)
    {
        println("Неправильный формат ввода!!!!!")
    }
}