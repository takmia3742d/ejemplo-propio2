package vehiculos

class AutoElectrico(marca: String, modelo: String, autonomia: Int) :
    VehiculoElectrico(marca, modelo, autonomia), Conducible {

    override val tipo = "Auto"

    override fun conducir(distancia: Int) {
        if (distancia > autonomia) {
            println("No puedes conducir esa distancia, la autonomía es de $autonomia km")
        } else {
            autonomia -= distancia
            bateria -= distancia / 2
            println("Condujiste $distancia km en el auto $marca $modelo. Batería: $bateria%")
        }
    }

    override fun info() {
        println("Auto Eléctrico $marca $modelo - Autonomía: $autonomia km, Batería: $bateria%")
    }
}
