import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.function.Executable

class Ex046Test {

  @Test
  @DisplayName("Сумма цифр числа")
  fun sumOfDigitsTest() {
    val testData = mapOf(
      123 to 6,
      322 to 7,
      1 to 1,
      0 to 10,
      3412 to 10,
      701118291 to 30,
    )
    assertAll(
      testData.map { (input, expected) ->
        Executable { assertEquals(expected, sumOfDigits(input), "число: $input") }
      },
    )
  }
}