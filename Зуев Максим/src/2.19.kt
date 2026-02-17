fun main(){
    try {
        println("Введи x1: ")
        var x1 = readln().toInt()
        println("Введи y1: ")
        var y1 = readln().toInt()
        println("Введи x2: ")
        var x2 = readln().toInt()
        println("Введи y2: ")
        var y2 = readln().toInt()
        println("Данные для первого прямоугольника: $x1 $y1 $x2 $y2")
        println("Введи x3: ")
        var x3 = readln().toInt()
        println("Введи y3: ")
        var y3 = readln().toInt()
        println("Введи x4: ")
        var x4 = readln().toInt()
        println("Введи y4: ")
        var y4 = readln().toInt()
        println("Данные для второго прямоугольника: $x3 $y3 $x4 $y4")

        var left1 = minOf(x1, x2)
        var right1 = maxOf(x1, x2)
        var bottom1 = minOf(y1, y2)
        var top1 = maxOf(y1, y2)

        var left2 = minOf(x3, x4)
        var right2 = maxOf(x3, x4)
        var bottom2 = minOf(y3, y4)
        var top2 = maxOf(y3, y4)

        var left = maxOf(left1, left2)
        var right = minOf(right1, right2)
        var bottom = maxOf(bottom1, bottom2)
        var top = minOf(top1, top2)

        var area = when {
            left < right && bottom < top -> (right - left) * (top - bottom)
            else -> 0.0
        }
        println("Площадь пересечения: $area")
    }
    catch (e: NumberFormatException)
    {
        println("Неправильный формат ввода!!!!!")
    }
}