import org.junit.jupiter.api.DisplayName
import kotlin.test.Test
import kotlin.test.assertEquals

class Ex027Test {

  @Test
  @DisplayName("Проверяем подсчёт сттистики")
  fun calculateStatisticsTest() {
    mapOf(
      listOf<Int>() to listOf(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0),
      listOf(1, 3, 2, -1) to listOf(3.0, -1.0, 3.0, -1.0, 2.5, 3.0, 1.0, 4.0, 5.0),
    ).forEach { (numbers, expected) ->
      calculateStatistics(numbers)
      assertEquals(expected[0], biggest.toDouble())
      assertEquals(expected[1], smallest.toDouble())
      assertEquals(expected[2], positivelAverage.toDouble(), 0.01)
      assertEquals(expected[3], negativeAverage.toDouble(), 0.01)
      assertEquals(expected[4], totalAverage.toDouble(), 0.01)
      assertEquals(expected[5], countOfPositive.toDouble())
      assertEquals(expected[6], countOfNegative.toDouble())
      assertEquals(expected[7], totalCount.toDouble())
      assertEquals(expected[8], sum.toDouble())
    }
  }
}