package autobase
open class Employee(
    var Name: String = "",
) {
    open fun ShowInfo(){
        println("Имя ${Name}")
        println("Профессия диспетчер")
    }
    open fun countPay(pay: Int, hours: Int): Int{
        var sum: Int = pay * hours
        return sum
    }
}