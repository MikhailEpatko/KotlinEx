import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex025Test {

  @Test
  @DisplayName("Проверяем анаграммы")
  fun concatenateTest() {
    listOf(
      Triple("", "", true),
      Triple("", "a", false),
      Triple("b", "a", false),
      Triple("карп", "парк", true),
      Triple("карп", "пар", false),
      Triple("лес", "сел", true),
      Triple("лис", "лес", false),
      Triple("abcde", "acedb", true),
      Triple("abcde", "acebdb", false),
      Triple("abcabbaedee", "abbebaacede", true),
      Triple("acedbababee", "beebebaacad", true),
    ).forEach { (first, second, expected) ->
      assertEquals(expected, isAnagram(first = first, second = second))
    }
  }
}