package mypackage

class SavingSimulator {
    fun simulate(finance: UserFinance, goal: Goal): SimulationResult {
        var current = finance.balance + goal.saved
        val monthlySaving = finance.incomePerMonth - finance.expensesPerMonth
        if (monthlySaving <= 0 && current<goal.targetAmount) {
            return SimulationResult(0, false)
        }
        var months = 0
        while (current<goal.targetAmount) {
            current += monthlySaving
            months++
            if (months > 1000) break
        }
        return SimulationResult(months, current>=goal.targetAmount)
    }
}