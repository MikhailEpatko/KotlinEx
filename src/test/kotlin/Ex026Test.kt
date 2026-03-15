import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex026Test {

  @Test
  @DisplayName("Проверяем сложение")
  fun calculateSumTest() {
    listOf(
      Triple(listOf(5), listOf(6), listOf(1, 1)),
      Triple(listOf(0), listOf(6), listOf(6)),
      Triple(listOf(5), listOf(0), listOf(5)),
      Triple(listOf(0), listOf(0), listOf(0)),
      Triple(listOf(2), listOf(1), listOf(3)),
      Triple(listOf(5, 0, 0), listOf(6, 3, 2), listOf(1, 1, 3, 2)),
    ).forEach { (first, second, expected) ->
      assertEquals(expected, calculateSum(first = first, second = second))
    }
  }
}