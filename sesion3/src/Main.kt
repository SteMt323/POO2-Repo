class Estudiante{
    var nombre = ""
    var edad = 0

    fun estudiar(){
        println("$nombre esta estudiando...")
    }
}

class Asignatura(private val nombre: String, private val precio: Double){
    fun getNombre(): String{
        return "La asignatura se llama: $nombre"
    }

    fun getPrecion(): Double{
        return precio
    }
}


fun main(){
    val estudiante = Estudiante()
    estudiante.nombre = "Duran Garcia"
    estudiante.edad = 50

    estudiante.estudiar()

    val poo = Asignatura("Poo", 250.0)
    println(poo.getNombre())
    println(poo.getPrecion())

}

