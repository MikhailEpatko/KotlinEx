import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex022Test {

  @Test
  @DisplayName("Проверяем сокращение имени")
  fun concatenateTest() {
    listOf(
      listOf("Иванов", "Сергей", "Петрович", "Иванов С. П."),
      listOf("Смит", "Джон", "", "Смит Д."),
      listOf("Сёмина", "Екатерина", "Григорьевна", "Сёмина Е. Г."),
      listOf("Пак", "Валентин", "", "Пак В."),
    ).forEach { (lastName, firstName, patronymic, expected) ->
      assertEquals(
        expected,
        getAbbreviation(
          lastName = lastName,
          firstName = firstName,
          patronymic = patronymic,
        ),
      )
    }
  }
}