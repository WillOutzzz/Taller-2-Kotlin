fun main() {
    val numeros = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    // Lambda para filtrar números pares
    val filtrarPares: (List<Int>) -> List<Int> = { lista ->
        lista.filter { it % 2 == 0 }
    }
    val pares = filtrarPares(numeros)
    println("Lista original: $numeros")
    println("Números pares: $pares")
}