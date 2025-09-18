fun main() {
    print("Ingrese una lista de números separados por espacios: ")
    val entrada = readLine() ?: ""
    // Lambda para convertir la entrada en lista de Doubles
    val convertirLista: (String) -> List<Double> = { str ->
        str.split(" ").mapNotNull { it.toDoubleOrNull() }
    }
    val numeros = convertirLista(entrada)
    if (numeros.isEmpty()) {
        println("No se ingresaron números válidos.")
        return
    }
    val promedio = numeros.average()
    println("El promedio de la lista es: $promedio")
}