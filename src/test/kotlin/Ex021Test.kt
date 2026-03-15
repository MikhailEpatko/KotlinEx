import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.function.Executable
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex021Test {

  @Test
  @DisplayName("Перевернуть строку")
  fun reverseStringTest() {
    val testData = mapOf(
      "123" to "321",
      " 32 2" to "2 23 ",
      "1" to "1",
      "" to "",
      null to null,
      "3412" to "2143",
      "701 118  291" to "192  811 107",
    )
    assertAll(
      testData.map { (input, expected) ->
        Executable { assertEquals(expected, reverseString(input), "строка: $input") }
      }
    )
  }
}