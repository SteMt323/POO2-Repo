class Estudiante(
    val name: String,
    val carnet: String,
    val carrer: String,
    val grade: String){

    fun mostrarDatos(): String{
        return "Nombre: $name \n Carnet: $carnet \n Grade: $grade \n Carnet: $carnet"
    }

}

fun main(){
    var estudiante1 = Estudiante("Steven", "24011094", "System", "3rd")
    var estudiante2 = Estudiante("Jose", "10101010", "Industrial", "4th")
    var estudiante3 = Estudiante("Maria", "14145410", "Medicine", "2nd")

    println(estudiante1.mostrarDatos())
    println(estudiante2.mostrarDatos())
    println(estudiante3.mostrarDatos())
}