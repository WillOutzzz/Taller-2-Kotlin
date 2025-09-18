fun main() {
    print("Ingrese un número para calcular su factorial: ")
    val numero = readLine()?.toIntOrNull() ?: 0
    if (numero < 0) {
        println("El factorial solo está definido para números positivos.")
        return
    }
    // Lambda para calcular factorial usando fold (reducción funcional)
    val calcularFactorial: (Int) -> Long = { n ->
        if (n == 0) 1L else (1..n).fold(1L) { acc, i -> acc * i }
    }
    val factorial = calcularFactorial(numero)
    println("El factorial de $numero es: $factorial")
}