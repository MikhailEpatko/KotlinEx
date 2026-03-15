/**
 * Нужно дописать функцию getSalaryById. чтобы она возвращала:
 * - зарплату работника, если работник с таким id будет найден функцией getEmployeeById,
 * - 0, если работник с таким id не будет найден функцией getEmployeeById.
 * Тесты: Ex037Test
 */
@Suppress("ktlint:standard:filename")
data class Employee2(
  val name: String,
  var salary: Int,
)

private fun getEmployeeById(id: Int): Employee2? = when (id) {
  1 -> Employee2("Mary", 20)
  2 -> null
  3 -> Employee2("John", 21)
  4 -> Employee2("Ann", 23)
  else -> null
}

fun getSalaryById(id: Int): Int = TODO()