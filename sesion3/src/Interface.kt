interface Calculadora{
    fun add(num1: Int, num2: Int): Int

    fun max(num1: Int, num2: Int): Int

    fun mix(num1: Int, num2: Int): Int
}

class MiCalc: Calculadora{
    override fun add(num1: Int, num2: Int): Int {
        return num1 + num2
    }

    override fun max(num1: Int, num2: Int): Int {
        if (num1 > num2){
            return num1
        }else{ return num2}
    }

    override fun mix(num1: Int, num2: Int): Int {
        if (num1 < num2){return num1}else{ return num2}
    }

}

fun main(args: Array<String>) {
    val miCalc = MiCalc()
    println(miCalc.add(2, 4))
    println(miCalc.max(2, 4))
    println(miCalc.mix(2, 4))
}