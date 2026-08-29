import Personas.Persona
import Empleados.Empleado
fun main() {
    val persona = Persona("Wilson", 21)
    val empleado = Empleado(
        "Veronica",
        19,
        "Desarrolladora Android",
        2500000.0)

    persona.presentarse()
    empleado.presentarse()
    empleado.mostrarPuesto()
}