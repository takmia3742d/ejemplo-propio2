package desafio

fun main() {
    val home = SmartHome()

    home.printSmartTvInfo()
    home.decreaseTvVolume()
    home.changeTvChannelToPrevious()

    println()

    home.printSmartLightInfo()
    home.decreaseLightBrightness()
}
