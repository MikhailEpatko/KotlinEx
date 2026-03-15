import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex030Test {

  @Test
  @DisplayName("Проверяем таблицу умножения")
  fun multiplicationTableTest() {
    listOf(
      Triple(1, 1, listOf("1")),
      Triple(
        0,
        2,
        listOf(
          "0 0 0",
          "0 1 2",
          "0 2 4",
        ),
      ),
      Triple(
        1,
        3,
        listOf(
          "1 2 3",
          "2 4 6",
          "3 6 9",
        ),
      ),
      Triple(
        5,
        8,
        listOf(
          "25 30 35 40",
          "30 36 42 48",
          "35 42 49 56",
          "40 48 56 64",
        ),
      ),
    ).forEach { (start, finish, expected) ->
      assertEquals(expected, multiplicationTable(start, finish))
    }
  }
}