import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.function.Executable
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex019Test {

  @Test
  @DisplayName("Тест: является ли строка палиндромом")
  fun isPalindromeTest() {
    val testData = mapOf(
      "топот" to true,
      "мадам" to true,
      "А роза упала на лапу Азора" to true,
      "101" to true,
      "бегония" to false,
      "" to false,
      " " to false,
      "   " to false,
    )
    assertAll(
      testData.map { (input, expected) ->
        Executable { assertEquals(expected, isPalindrome(input), "строка: '$input'") }
      }
    )
  }
}