data class Tarea(val descripcion: String, var completada: Boolean = false)
fun main() {
    // Lista mutable para las tareas
    val tareas = mutableListOf<Tarea>()
    println("=== Programa de Tareas ===")
    // Lambda para agregar una tarea
    val agregarTarea: (String) -> Unit = { desc ->
        if (desc.isNotEmpty()) {
            tareas.add(Tarea(desc))
            println("Tarea agregada: $desc")
        } else {
            println("La descripción no puede estar vacía.")
        }
    }
    // Lambda para mostrar todas las tareas
    val mostrarTodas: () -> Unit = {
        if (tareas.isEmpty()) {
            println("No hay tareas registradas.")
        } else {
            println("\n--- Lista de Tareas ---")
            tareas.forEachIndexed { index, tarea ->
                val estado = if (tarea.completada) "Completada" else "Pendiente"
                println("${index + 1}. ${tarea.descripcion} - $estado")
            }
        }
    }
    // Lambda para marcar una tarea como completada (por índice)
    val marcarCompletada: (Int) -> Unit = { index ->
        if (index > 0 && index <= tareas.size) {
            tareas[index - 1].completada = true
            println("Tarea $index marcada como completada.")
        } else {
            println("Índice inválido.")
        }
    }
    var opcion: String?
    do {
        println("\nMenú:")
        println("1. Agregar una tarea")
        println("2. Ver todas las tareas")
        println("3. Marcar una tarea como completada (ingrese número)")
        println("4. Salir")
        print("Elija una opción: ")
        opcion = readLine()

        when (opcion) {
            "1" -> {
                print("Ingrese la descripción: ")
                val desc = readLine() ?: ""
                agregarTarea(desc)
            }
            "2" -> mostrarTodas()
            "3" -> {
                print("Ingrese el número de la tarea: ")
                val num = readLine()?.toIntOrNull() ?: 0
                marcarCompletada(num)
            }
            "4" -> println("¡Programa finalizado!")
            else -> println("Opción no válida.")
        }
    } while (opcion != "4")
}