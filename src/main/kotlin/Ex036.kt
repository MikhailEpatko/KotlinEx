/**
 * Нужно написать отдельную функцию, которая будет возвращать объект Employee со случайно выбранными именем и зарплатой.
 *
 * Имя должно быть выбрано из списка names.
 * Зарплата должна входить в диапазон от minSalary до maxSalary.
 *
 * Подсказки:
 * - У списка есть функция .random(), которая возвращает случайный элемент из списка.
 * - Функция Random.nextInt(from = ..., until = ...) возвращает случайное число типа Int из заданного диапазона.
 * Тесты должны подтвердить корректность кода:
 * Тесты: Ex036Test
 */
@Suppress("ktlint:standard:filename")
data class Employee1(
  val name: String,
  var salary: Int,
)

fun generateRandomEmployee1(
  names: List<String>,
  minSalary: Int,
  maxSalary: Int,
): Employee1 {
  TODO()
}