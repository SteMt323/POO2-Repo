class Bus(
    var numeroRuta: String,
    var capacidad: Int,
    var conductor: String
){

    fun iniciarRuta(): String{
        return "Ruta: $numeroRuta \nA Cargo: $conductor \nCapacidad: $capacidad"
    }
}

fun main(){
    var ruta1 = Bus("001", 40, "Munguia")
    var ruta2 = Bus("002", 40, "Mario")

    println(ruta1.iniciarRuta())
    println(ruta2.iniciarRuta())
}