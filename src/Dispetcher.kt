import autobase.Employee
import javax.print.attribute.standard.JobHoldUntil

class Dispetcher(var empName: String): Employee(empName) {
    override fun ShowInfo(){
        println("Имя ${Name}")
        println("Профессия диспетчер")
    }
    override fun countPay(pay: Int, hours: Int): Int{
        var sum: Int = pay * hours
        return sum
    }
    fun assignTrip(driver: Driver, avto: Avto, trip: Trip){
        return if(!driver.isBlocked && !avto.isBroken){
            println("Диспетчер ${Name} назначил водителя ${driver.Name} на рейс в ${trip.Destination}")
        }
        else{
            println("Диспетчер ${Name} не может назначить водителя ${driver.Name}, так как он отстранен или авто сломано")
        }
    }
    fun blockDriver(driver: Driver){
        driver.isBlocked = true
        println("Диспетчер ${Name} отстранил водителя ${driver.Name} от работы")
    }
}