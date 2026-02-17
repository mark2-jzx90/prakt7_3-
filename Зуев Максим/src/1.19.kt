fun main(){
    try {
        var iron = 7.9
        var molarMass = 56
        var N = 6.02 * Math.pow(10.0, 23.0)
        println("Введи объём: ")
        var v = readln().toDouble()
        if(v > 0){
            var mass = iron * v
            var moles = mass / molarMass
            var atom = moles * N
            println("Объём: $v см³")
            println("Кол-во атомов: $atom")
        }
        else{
            println("Объём должен быть положительным!")
        }
    }
    catch (e: NumberFormatException)
    {
        println("Неправильный формат ввода!!!!!")
    }
}