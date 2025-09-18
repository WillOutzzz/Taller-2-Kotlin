class Persona(val nombre: String, val edad: Int) {
    // Método para mostrar información, usando una lambda para formatear
    fun mostrarInformacion() {
        val formatear: (String, Int) -> String = { n, e -> "Nombre: $n, Edad: $e" }
        println(formatear(nombre, edad))
    }
}
fun main() {
    val persona = Persona("Williams", 23)
    persona.mostrarInformacion()  // Salida: Nombre: Juan, Edad: 25
}