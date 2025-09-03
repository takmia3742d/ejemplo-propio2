package vehiculos

class MotoElectrica(marca: String, modelo: String, autonomia: Int) :
    VehiculoElectrico(marca, modelo, autonomia), Conducible {

    override val tipo = "Moto"

    override fun conducir(distancia: Int) {
        if (distancia > autonomia) {
            println("No puedes conducir esa distancia, la autonomía es de $autonomia km")
        } else {
            autonomia -= distancia
            bateria -= distancia / 3
            println("Condujiste $distancia km en la moto $marca $modelo. Batería: $bateria%")
        }
    }

    override fun info() {
        println("Moto Eléctrica $marca $modelo - Autonomía: $autonomia km, Batería: $bateria%")
    }
}
