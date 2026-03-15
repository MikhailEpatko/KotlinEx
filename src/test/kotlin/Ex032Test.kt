import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex032Test {

  @Test
  @DisplayName("Проверяем сортировку списка")
  fun sortInOrderTest() {
    listOf(
      Triple(listOf(0), true, listOf(0)),
      Triple(listOf(1), false, listOf(1)),
      Triple(listOf(), true, listOf()),
      Triple(listOf(), false, listOf()),
      Triple(listOf(1, 2, 3), true, listOf(1, 2, 3)),
      Triple(listOf(1, 2, 3), false, listOf(3, 2, 1)),
      Triple(listOf(-3, 2, -1, 0), true, listOf(-3, -1, 0, 2)),
      Triple(listOf(-3, 2, -1, 0), false, listOf(2, 0, -1, -3)),
    ).forEach { (source, asc, expected) ->
      assertEquals(expected, sortInOrder(source = source, asc = asc))
    }
  }
}