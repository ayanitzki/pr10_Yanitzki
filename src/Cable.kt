open class Cable(
    type: String,
    coresCount: Int,
    diametr: Double
): CableBase(type, coresCount, diametr), Print {
    constructor(): this(type = "", coresCount = 0, diametr = 0.0)

    override fun calcQuality(): Double {
        return diametr / coresCount
    }

    override fun ShowInfo() {
        println("Тип кабеля: $type")
        println("Количество жил: $coresCount")
        println("Диаметр: $diametr")
        println("Качество Q = диаметр / количество жил = ${calcQuality()}")
    }
}