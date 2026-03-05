class Trip(
    var Destination: String = "",
    var car: Avto
){
    var isCompleted: Boolean = false
    var driverComm: String = ""
    fun PrintInfo(){
        println("Рейс в $Destination на машине ${car.plate}")
    }
}