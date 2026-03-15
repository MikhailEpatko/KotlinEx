import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex033Test {

  @Test
  @DisplayName("Функция должна правильно установить, отсортирован ли список в порядке возрастания")
  fun calculateSumTest() {
    listOf(
      Pair(listOf(0), true),
      Pair(listOf(1), true),
      Pair(listOf(1, 2, 3), true),
      Pair(listOf(1, 2, 6, 8, 1000), true),
      Pair(listOf(1, -2, 3), false),
      Pair(listOf(), false),
      Pair(listOf(-1, -2, -3), false),
      Pair(listOf(-3), true),
      Pair(listOf(-3, -2), true),
    ).forEach { (source, expected) ->
      assertEquals(expected, checkIsSorted(source))
    }
  }
}