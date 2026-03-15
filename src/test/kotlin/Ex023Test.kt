import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex023Test {

  @Test
  @DisplayName("Проверяем объединение строк")
  fun concatenateTest() {
    listOf(
      listOf("aaa", "bb", "c", "dddd") to "aaa bb c dddd",
      listOf("aaa") to "aaa",
      listOf("b b b") to "b b b",
      listOf("c c", "dd") to "c c dd",
      emptyList<String>() to "",
    ).forEach { (source, expected) ->
      assertEquals(expected, concatenate(source = source))
    }
  }
}