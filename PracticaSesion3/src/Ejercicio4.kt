open class Employee(var name: String, var salary: Double){
    open fun presentation(): String{
        return "Nombre: $name, salary: $salary"
    }
}

class Developer(name: String, salary: Double, var lenguaje: String): Employee(name, salary) {
    override fun presentation(): String{
        return "${super.presentation()}\nLenguaje: $lenguaje"
    }
}

fun main(){
    var developer1 = Developer("Steven", 2000.00, "TypeScript")
    println(developer1.presentation())
}