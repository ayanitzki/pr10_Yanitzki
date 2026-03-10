class ShieldedCable(
    type: String,
    coresCount: Int,
    diametr: Double,
    var hasBraid: Boolean = false
): Cable(type, coresCount, diametr) {
    constructor(): this(type = "", coresCount = 0, diametr = 0.0, hasBraid = false)

    override fun calcQuality(): Double {
        var baseQuality = super.calcQuality()
        return if (hasBraid){
            baseQuality * 2.0
        }
        else{
            baseQuality * 0.7
        }
    }

    override fun ShowInfo() {
        println("Тип кабеля: $type")
        println("Количество жил: $coresCount")
        println("Диаметр: $diametr")
        println("Наличие оплеики: $hasBraid")
        println("Базовое качество Q = диаметр / количество жил = ${super.calcQuality()}")
        println("Качество Qp = ${calcQuality()}")
    }
}