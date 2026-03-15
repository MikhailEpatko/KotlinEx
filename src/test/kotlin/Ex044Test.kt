import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class Ex044Test {

  @Test
  @DisplayName("Удалить дубликаты из списка чисел")
  fun deleteDuplicatesTest1() {
    val input = listOf(2, 4, 5, null, 5, 4, 2, 3, 3, 1, null)
    val expected = listOf(2, 4, 5, null, 3, 1)

    assertEquals(expected, deleteDuplicates(input))
  }

  @Test
  @DisplayName("Удалить дубликаты из списка строк")
  fun deleteDuplicatesTest2() {
    val input = listOf("a", null, "b", "a", "a", "b", null, "d", "b", "a")
    val expected = listOf("a", null, "b", "d")

    assertEquals(expected, deleteDuplicates(input))
  }
}