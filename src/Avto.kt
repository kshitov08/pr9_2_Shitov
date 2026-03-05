class Avto(
    var plate:String,
    var isBroken: Boolean
){
    fun PrintInfo(){
        println("Автомобиль ${plate}. Нужен ремонт?(${isBroken})")
    }
}