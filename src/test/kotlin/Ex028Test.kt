import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex028Test {

  @Test
  @DisplayName("Проверяем получение простых чисел")
  fun getPrimeNumbersLessThanTest() {
    mapOf(
      20 to listOf(2, 3, 5, 7, 11, 13, 17, 19),
      2 to listOf(2),
      1 to emptyList(),
      0 to emptyList(),
      -7 to emptyList(),
    ).forEach { (number, expected) ->
      assertEquals(expected, getPrimeNumbersLessThan(number).sorted())
    }
  }
}