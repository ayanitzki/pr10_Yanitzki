abstract class CableBase(
    var type: String,
    var coresCount: Int,
    var diametr: Double
) {
    abstract fun calcQuality(): Double
}