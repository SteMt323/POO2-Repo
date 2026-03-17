data class Student(
    val cif: String,
    val nombre: String,
    val carrera: String,
    val promedio: Double
){
    fun saludar():String{
        return "$cif, $nombre"
    }
}

fun main(){
    val duran = Student("24011094", "Duran", "Garcia", 90.5)
}