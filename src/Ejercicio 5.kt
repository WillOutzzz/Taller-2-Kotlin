open class Person(val nombre: String, val edad: Int) {
    open fun mostrarInfo() {
        println("Nombre: $nombre, Edad: $edad")
    }
}
class Estudiante(nombre: String, edad: Int, val calif: Double) : Person(nombre, edad) {
    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Calificación: $calif")
    }
}
fun main() {
    val person = Person("Williams", 23)
    person.mostrarInfo()

    val estudiante = Estudiante("Williams", 23, 5.0)
    estudiante.mostrarInfo()

}