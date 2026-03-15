import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.function.Executable
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex018Test {

  @Test
  @DisplayName("Тест подсчёта количества цифр в числе")
  fun countDigitsTest() {
    val testData = mapOf(
      123 to 3,
      11 to 2,
      0 to 1,
      -54345 to 5,
    )
    assertAll(
      testData.map { (input, expected) ->
        Executable { assertEquals(expected, countDigits(input), "число: '$input'") }
      }
    )
  }
}