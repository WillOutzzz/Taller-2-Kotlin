interface Operaciones {
    fun sumar(a: Int, b: Int): Int
    fun restar(a: Int, b: Int): Int
}
class Calculadora : Operaciones {
    override fun sumar(a: Int, b: Int): Int {
        val operacion: (Int, Int) -> Int = { x, y -> x + y }
        return operacion(a, b)
    }

    override fun restar(a: Int, b: Int): Int {
        val operacion: (Int, Int) -> Int = { x, y -> x - y }
        return operacion(a, b)
    }
}
fun main() {
    val calc = Calculadora()
    println("Elija la operación (1 para sumar, 2 para restar):")
    val opcion = readLine()?.toIntOrNull()

    println("Ingrese el primer número:")
    val num1 = readLine()?.toIntOrNull() ?: 0

    println("Ingrese el segundo número:")
    val num2 = readLine()?.toIntOrNull() ?: 0
    when (opcion) {
        1 -> println("Resultado de la suma: ${calc.sumar(num1, num2)}")
        2 -> println("Resultado de la resta: ${calc.restar(num1, num2)}")
        else -> println("Opción no válida. Por favor, elija 1 para sumar o 2 para restar.")
    }
}