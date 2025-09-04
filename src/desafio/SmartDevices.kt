package desafio

open class SmartDevice(
    val name: String,
    val category: String
) {
    var deviceStatus = "off"
        protected set
    var deviceTurnOnCount = 0
        protected set

    open val deviceType = "Unknown"

    open fun turnOn() {
        deviceStatus = "on"
        deviceTurnOnCount++
    }
    open fun turnOff() {
        deviceStatus = "off"
    }
    fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}

class SmartTvDevice(
    name: String,
    category: String
) : SmartDevice(name, category) {

    override val deviceType = "TV"
    private var volume = 50
    private var channel = 1

    fun decreaseVolume() {
        if (deviceStatus == "on") {
            volume = (volume - 1).coerceAtLeast(0)
            println("$name volume decreased to $volume")
        }
    }

    fun previousChannel() {
        if (deviceStatus == "on") {
            channel = (channel - 1).coerceAtLeast(1)
            println("$name changed to channel $channel")
        }
    }
}

class SmartLightDevice(
    name: String,
    category: String
) : SmartDevice(name, category) {

    override val deviceType = "Light"
    private var brightness = 100

    fun decreaseBrightness() {
        if (deviceStatus == "on") {
            brightness = (brightness - 10).coerceAtLeast(0)
            println("$name brightness decreased to $brightness")
        }
    }
}
