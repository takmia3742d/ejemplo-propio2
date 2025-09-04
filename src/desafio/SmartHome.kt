package desafio

class SmartHome {
    private val smartTv = SmartTvDevice("Living Room TV", "Entertainment")
    private val smartLight = SmartLightDevice("Bedroom Light", "Lighting")

    init {
        smartTv.turnOn()
        smartLight.turnOn()
    }
    fun decreaseTvVolume() {
        smartTv.decreaseVolume()
    }
    fun changeTvChannelToPrevious() {
        smartTv.previousChannel()
    }
    fun printSmartTvInfo() {
        smartTv.printDeviceInfo()
    }
    fun printSmartLightInfo() {
        smartLight.printDeviceInfo()
    }
    fun decreaseLightBrightness() {
        smartLight.decreaseBrightness()
    }
}
