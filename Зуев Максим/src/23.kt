fun main(){
    try {
        println("Введи x: ")
        var x = readln().toInt()
        println("Введи y: ")
        var y = readln().toInt()
        println("Введи номер граифка (a-d)")
        var variant = readln()

        var result = when (variant) {
            "a" -> when {
                x in -3..1 && y in -1..1 -> "Принадлежит области a"
                else -> "Не принадлежит области a"
            }
            "b" -> when {
                x in -1..1 && y in -2..2 -> "Принадлежит области b"
                else -> "Не принадлежит области b"
            }
            "c" -> when {
                x in -1..1 && y in -1..2 -> "Принадлежит области c"
                else -> "Не принадлежит области c"
            }
            "d" -> when{
                x in -2..1 && y in -2..1 -> "Принадлежит области d"
                else ->"Не принадлежит области d"
            }else-> "Ошибка"

        }

        println("$result")
    }
    catch (e: NumberFormatException)
    {
        println("Неправильный формат ввода!!!!!")
    }
}