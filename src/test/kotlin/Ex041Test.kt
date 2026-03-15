import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.function.Executable

class Ex041Test {

  @Test
  @DisplayName("Можно добавить в список элементы, проверить их наличие и получить элементы по индексу")
  fun addGetAndContains() {
    val numbers = MyList<Int>()
    numbers.add(1)
    numbers.add(2)
    numbers.add(null)
    numbers.add(-2)
    numbers.add(-1)

    assertTrue(numbers.contains(1))
    assertTrue(numbers.contains(1))
    assertTrue(numbers.contains(2))
    assertTrue(numbers.contains(null))
    assertTrue(numbers.contains(-2))
    assertTrue(numbers.contains(-1))
    assertTrue(numbers.contains(10))
    assertEquals(5, numbers.size)
    assertEquals(1, numbers[0])
    assertEquals(2, numbers[1])
    assertEquals(null, numbers[2])
    assertEquals(-2, numbers[3])
    assertEquals(-1, numbers[4])
  }

  @Test
  @DisplayName("Можно изменить значение элемента по индексу")
  fun set() {
    val numbers = MyList<Int>()
    numbers.add(1)
    numbers.add(null)
    numbers.add(3)
    numbers[1] = 2

    assertTrue(numbers.contains(1))
    assertTrue(numbers.contains(2))
    assertTrue(numbers.contains(3))
    assertFalse(numbers.contains(null))
    assertEquals(3, numbers.size)
    assertEquals(1, numbers[0])
    assertEquals(2, numbers[1])
    assertEquals(3, numbers[2])
  }

  @Test
  @DisplayName("Можно удалить элемент по индексу")
  fun removeByIndex() {
    val numbers = MyList<Int>()
    numbers.add(1)
    numbers.add(null)
    numbers.add(2)

    numbers.removeByIndex(1)

    assertTrue(numbers.contains(1))
    assertTrue(numbers.contains(2))
    assertFalse(numbers.contains(null))
    assertEquals(2, numbers.size)
    assertEquals(1, numbers[0])
    assertEquals(2, numbers[1])
  }

  @Test
  @DisplayName("Нельзя удалить элемент по несуществующему индексу")
  fun removeByIndexException() {
    val numbers = MyList<Int>()
    numbers.add(1)
    val testData = listOf(-1, 1, 2, 3, -3)

    assertAll(
      testData.map { idx ->
        Executable { assertThrows<ArrayIndexOutOfBoundsException> { numbers.removeByIndex(idx) } }
      }
    )
  }

  @Test
  @DisplayName("Можно удалить элементы по значению")
  fun removeByValue1() {
    val numbers = MyList<Int>()
    numbers.add(1)
    numbers.add(null)
    numbers.add(null)
    numbers.add(2)
    numbers.add(null)

    numbers.remove(null)

    assertEquals(2, numbers.size)
    assertTrue(numbers.contains(1))
    assertTrue(numbers.contains(2))
    assertFalse(numbers.contains(null))
    assertEquals(1, numbers[0])
    assertEquals(2, numbers[1])
  }

  @Test
  @DisplayName("При удалении несуществующих элементов ошибки не будет")
  fun removeByValue2() {
    val numbers = MyList<Int>()
    numbers.add(1)
    numbers.add(2)

    numbers.remove(3)

    assertEquals(2, numbers.size)
    assertTrue(numbers.contains(1))
    assertTrue(numbers.contains(2))
    assertFalse(numbers.contains(3))
    assertEquals(1, numbers[0])
    assertEquals(2, numbers[1])
  }
}