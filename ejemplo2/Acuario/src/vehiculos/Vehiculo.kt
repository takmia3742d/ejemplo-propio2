package vehiculos

abstract class VehiculoElectrico(
    val marca: String,
    val modelo: String,
    var autonomia: Int // en km
) {
    abstract val tipo: String

    open var bateria: Int = 100 // porcentaje
        set(value) {
            field = if (value in 0..100) value else 100
        }

    fun cargarBateria() {
        println("Cargando batería de $tipo $marca $modelo...")
        bateria = 100
        println("Batería cargada al 100%")
    }

    abstract fun info()
}

interface Conducible {
    fun conducir(distancia: Int)
}
