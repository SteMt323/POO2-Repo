package examples

fun main(args: Array<String>) {
    val age: Int = 45
    val name: String = "Duran"
    val salary: Double = 1250.0
    val isSingle: Boolean = false
    println("Nonmbre $name tiene $age.")
    println("Posee un salario de $ $salary semanal")
    if (isSingle){
        println("Es feliz")
    }else{
        println("Es feliz, pero solo con una mujer")
    }
    println("$name ha tenido estas novias:")
    for(i in 1..10 step 2){
        println("Novia # $i ")
    }

    println("Esperando a la indicada.")
    for(i in 10 downTo 1 step 2){
        println("La indicada $i ")
    }
    println("Lo siente en otra vida sera.")



}