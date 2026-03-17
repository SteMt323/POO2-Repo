class Product(
    var nombre: String,
    var precio: Double,
    var cantidad: Int
){

    fun printProduct(): String{
        return "Nombre: $nombre \n Precio: $precio \n Cantidad: $cantidad"
    }
}

fun main(){
    var arroz = Product("arroz", 100.50, 20)
    var frijoles = Product("frijoles", 100.50, 20)
    var azucar = Product("azucar", 100.50, 20)
    var aceite = Product("aceite", 100.50, 20)
    var jabon = Product("jabon", 100.50, 20)

    println(arroz.printProduct())
    println(frijoles.printProduct())
    println(azucar.printProduct())
    println(aceite.printProduct())
    println(jabon.printProduct())
}