import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.function.Executable

class Ex043Test {

  @Test
  @DisplayName("Перевернуть список строк")
  fun reverseList2() {
    val input = listOf("a", null, "b", "a", "a", "b", null, "d", "b", "a")
    val expected = listOf("a", "b", "d", null, "b", "a", "a", "b", null, "a")

    assertEquals(expected, reverse(input))
  }

  @Test
  @DisplayName("Перевернуть списки чисел")
  fun reverseList3() {
    val testData = mapOf(
      emptyList<Int>() to emptyList(),
      listOf(12) to listOf(12),
      listOf(null) to listOf(null),
      listOf(1, 2) to listOf(2, 1),
      listOf(1, 2, 3) to listOf(3, 2, 1),
      listOf(2, 4, 5, null, 3, 3, 1, null) to listOf(null, 1, 3, 3, null, 5, 4, 2),
    )

    assertAll(
      testData.map { (input, expected) ->
        Executable { assertEquals(expected, reverse(input), "исходный список: '$input'") }
      }
    )
  }
}