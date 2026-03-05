import autobase.Employee

class Driver(var empName: String): Employee(empName) {
    var isBlocked: Boolean = false
    override fun ShowInfo(){
        println("Имя ${Name}")
        println("Профессия водитель")
    }
    override fun countPay(pay: Int, hours: Int): Int{
        var sum: Int = pay * hours
        return sum
    }
    fun reportTrip(trip: Trip, avto: Avto){
        if(isBlocked){
            println("Водитель ${Name} отстранен после рейса ${trip.Destination} и не может работать")
        }
        else{
            println("Водитель ${Name} доехал до пункта назначения")
        }
    }
    fun requestRepair(avto: Avto) {
        avto.isBroken = true
        println("Водитель ${Name} подал заявку на ремонт автомобиля ${avto.plate}")
    }
}