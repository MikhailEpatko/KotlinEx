import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex031Test {

  @Test
  @DisplayName("Проверяем фильтрацию чисел")
  fun filterUniqueSumsTest() {
    mapOf(
      listOf(1, 1, 2, 1, 3, 2, 5, 3, 4, 1, 3) to listOf(1, 2, 3, 5, 4),
      listOf(0) to listOf(0),
      listOf(3, 1, 3, 1, 2) to emptyList(),
      emptyList<Int>() to emptyList(),
    ).forEach { (numbers, expected) ->
      assertEquals(expected.sorted(), filterUniqueSums(numbers).sorted())
    }
  }
}