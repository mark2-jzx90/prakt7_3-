import kotlin.math.sqrt
fun main(){
    try {
        println("Введи первую сторону прямоугольника: ")
        var storona1 = readln().toDouble()
        println("Введи второую сторону прямоугольника: ")
        var storona2 = readln().toDouble()
        if(storona1 > 0 && storona2 > 0)
        {
            var perimeter = 2 *(storona1 + storona2)
            var ploshad = storona1 + storona2
            var diagonal = sqrt(storona1 * storona1 + storona2 * storona2)
            println("Периметер: $perimeter")
            println("Площадь: $ploshad")
            println("Диагональ: $diagonal")
        }
        else
        {
            println("Стороны должны быть положительными!!!!!")
        }
    }
    catch (e: NumberFormatException)
    {
        println("Неправильный формат ввода!!!!!")
    }
}