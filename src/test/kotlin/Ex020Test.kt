import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.function.Executable
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex020Test {

  @Test
  @DisplayName("Проверить скобки в строке")
  fun isParenthesesCorrectTest() {
    val testData = mapOf(
      "" to true,
      "()" to true,
      "()[]{}" to true,
      "(]" to false,
      "([])" to true,
      "([)]" to false,
    )

    assertAll(
      testData.map { (input, expected) ->
        Executable { assertEquals(expected, isParenthesesCorrect(input), "строка: '$input'") }
      }
    )
  }
}