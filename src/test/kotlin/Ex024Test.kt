import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex024Test {

  @Test
  @DisplayName("Проверяем сжатие строк")
  fun compressTest() {
    listOf(
      "aaabbcaadddd" to "a3b2c1a2d4",
      "" to "",
      "a" to "a1",
      "abcxyz" to "a1b1c1x1y1z1",
      "ttttttttt" to "t9",
    ).forEach { (source, expected) ->
      assertEquals(expected, compress(source = source))
    }
  }
}