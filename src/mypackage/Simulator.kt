package mypackage

fun main() {
    println("=== Симулятор накоплений ===")
    print("Баланс: ")
    val balance = readLine()?.toDouble() ?: 0.0
    print("Доход: ")
    val income = readLine()?.toDouble() ?: 0.0
    print("Расходы: ")
    val expenses = readLine()?.toDouble() ?: 0.0
    val finance = UserFinance(balance, income, expenses)
    val goals = mutableListOf<Goal>()
    println("\nДобавьте цели (пустая строка — завершить):")
    while (true) {
        print("Название цели: ")
        val name = readLine() ?: ""
        if (name == "") break
        print("Сумма: ")
        val amount = readLine()?.toDouble() ?: 0.0
        goals.add(Goal(name, amount))
    }
    while (true) {
        print("\nХотите добавить деньги на цель? (да/нет): ")
        val answer = readLine() ?: "нет"
        if (answer.lowercase() == "да") {
            println("\nСписок целей:")
            for ((i, g) in goals.withIndex()) {
                println("${i + 1}. ${g.name} — накоплено ${g.saved}/${g.targetAmount}")
            }
            print("Номер цели: ")
            val index = (readLine()?.toInt() ?: 1) - 1
            print("Сумма для добавления: ")
            val addAmount = readLine()?.toDouble() ?: 0.0
            goals[index].addToGoal(addAmount)
            println("Теперь в цели '${goals[index].name}' накоплено ${goals[index].saved}")
        } else break
    }
    val simulator = SavingSimulator()
    println("\n=== Итоги по целям ===")
    for (goal in goals) {
        val result = simulator.simulate(finance, goal)
        if (result.reached) println("Цель '${goal.name}' - через ${result.monthsNeeded} мес.")
        else println("Цель '${goal.name}' - недостижима")
    }
}