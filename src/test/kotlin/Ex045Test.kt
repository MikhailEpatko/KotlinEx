import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.function.Executable

class Ex045Test {

  @Test
  @DisplayName("Проверить скобки в строке")
  fun mergeIntervalsTest() {
    val testData = mapOf(
      listOf(
        Interval(1, 3),
        Interval(2, 6),
        Interval(8, 10),
        Interval(15, 18),
      ) to listOf(
        Interval(1, 6),
        Interval(8, 10),
        Interval(15, 18),
      ),
      listOf(Interval(1, 4), Interval(4, 5)) to listOf(Interval(1, 5)),
      listOf(Interval(4, 7), Interval(1, 4)) to listOf(Interval(1, 7)),
      emptyList<Interval>() to emptyList(),
    )

    assertAll(
      testData.map { (source, expected) ->
        Executable { assertEquals(expected, mergeIntervals(source), "интервалы: '$source'") }
      }
    )
  }
}