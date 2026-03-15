import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class Ex042Test {

  @Test
  @DisplayName("Удалить дубликаты из списка чисел")
  fun deleteDuplicatesTest1() {
    val input = listOf(1, 2, 3, 4, 5, null, 5, 4, 2, 3, 3, 1, null)
    val expected = listOf(5, 4, null, 2, 3, 1)

    assertEquals(expected.sortedBy { it }, deleteDuplicates(input).sortedBy { it })
  }

  @Test
  @DisplayName("Удалить дубликаты из списка строк")
  fun deleteDuplicatesTest2() {
    val input = listOf("a", null, "b", "a", "a", "b", null, "d", "b", "a")
    val expected = listOf("a", "d", null, "b")

    assertEquals(expected.sortedBy { it }, deleteDuplicates(input).sortedBy { it })
  }
}