fun main() {
    println("Ingrese el número de elementos de la secuencia de Fibonacci:")
    val limite = readLine()?.toIntOrNull() ?: 10 // Por defecto 10 si la entrada no es válida
    // Lambda para generar la secuencia de Fibonacci
    val generarFibonacci: (Int) -> List<Long> = { n ->
        generateSequence(Pair(0L, 1L)) { Pair(it.second, it.first + it.second) }
            .map { it.first }
            .take(n)
            .toList()
    }
    val fibonacci = generarFibonacci(limite)
    println("Los primeros $limite números de Fibonacci son: $fibonacci")
}