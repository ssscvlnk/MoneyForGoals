package mypackage

open class Goal(
    var name: String?,
    var targetAmount: Double
) {
    var saved: Double = 0.0
    fun addToGoal(amount: Double) {
        saved += amount
    }
}