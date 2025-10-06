// 11.60
//fun main() {
//    val numbers = intArrayOf(15, 25, 35, 10, 60, 5, 45, 30)
//    // а)
//    val sumGreaterThan20 = numbers.filter { it > 20 }.sum()
//    val conditionA = sumGreaterThan20 > 100
//    println("а) Сумма элементов больше 20 ($sumGreaterThan20) превышает 100: $conditionA")
//    // б)
//    val sumLessThan50 = numbers.filter { it < 50 }.sum()
//    val conditionB = sumLessThan50 % 2 == 0
//    println("б) Сумма элементов меньше 50 ($sumLessThan50) является четным числом: $conditionB")
//}
// 12.57
import kotlin.random.Random

fun main() {
    val employees = 18
    val months = 12

    val salaries = Array(employees) {
        DoubleArray(months) { Random.nextDouble(30000.0, 150000.0) }
    }

    var totalSum = 0.0

    for (employee in 0 until employees) {
        for (month in 0 until months) {
            totalSum += salaries[employee][month]
        }
    }

    println("Общая заработанная сумма для 18 сотрудников:")
    println("${"%.2f".format(totalSum)} руб.")
}