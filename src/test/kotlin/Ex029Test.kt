import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex029Test {

  @Test
  @DisplayName("Проверяем сложение чисел")
  fun sumOfNumbersInRangeTest() {
    listOf(
      Triple(0, 0, 0),
      Triple(-3, 4, 4),
      Triple(5, -3, 9),
      Triple(1, -1, 0),
      Triple(1, 1, 1),
      Triple(7, 7, 1),
      Triple(7, 1, 28),

    ).forEach { (from, to, expected) ->
      assertEquals(expected, sumOfNumbersInRange(from = from, to = to))
    }
  }
}