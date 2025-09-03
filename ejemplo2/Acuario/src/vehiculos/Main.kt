package vehiculos

fun main() {
    val tesla = AutoElectrico("Tesla", "Model 3", 500)
    val scooter = MotoElectrica("NIU", "MQi+", 120)

    println("=== VEHÍCULOS ===")
    tesla.info()
    scooter.info()

    println("\n=== CONDUCIR ===")
    tesla.conducir(150)
    scooter.conducir(60)

    println("\n=== ESTADO POST-CONDUCCIÓN ===")
    tesla.info()
    scooter.info()

    println("\n=== CARGANDO ===")
    tesla.cargarBateria()
    scooter.cargarBateria()

    println("\n=== FINAL ===")
    tesla.info()
    scooter.info()
}
