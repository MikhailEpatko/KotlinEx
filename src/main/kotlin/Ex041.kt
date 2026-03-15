/**
 * Дописать функции односвязного списка.
 *
 * Тесты: Ex040Test
 */
@Suppress("ktlint:standard:filename")
class MyList<T> {

  private data class Node<T>(
    val value: T?,
    val next: Node<T?>? = null,
  )

  private var first: Node<T?>? = null
  private var last: Node<T?>? = null
  var size = 0

  /**
   * Добавить элемент в список.
   * Всегда добавляет элементы в конец списка.
   * @param value значение элемента для добавления в список
   */
  fun add(value: Int?) {
    TODO("Реализовать")
  }

  /**
   * Установить значение элемента по индексу.
   * Всегда добавляет элементы в конец списка.
   * @param idx индекс элемента
   * @param value новое значение элемента
   * @throws ArrayIndexOutOfBoundsException если нет элемента с таким индексом
   */
  operator fun set(
    idx: Int,
    value: Int?,
  ) {
    TODO("Реализовать")
  }

  /**
   * Удалить из списка элемент по индексу
   * @param idx индекс элемента
   * @return значение удалённого элемента
   */
  fun removeByIndex(idx: Int): T {
    TODO("Реализовать")
  }

  /**
   * Удалить из списка все элементы с таким значением.
   * Удаляет из списка все элементы, имеющие такое значение.
   * @param value значение, которое необходимо удалить из списка
   */
  fun remove(value: T?) {
    TODO("Реализовать")
  }

  /**
   * Проверить: имеется ли такое значение в списке.
   * @param value значение, которое необходимо проверить
   * @return true - значение есть в списке, false - значения нет в списке
   */
  fun contains(value: T?): Boolean {
    TODO("Реализовать")
  }

  /**
   * Получить значение элемента по индексу
   * @param idx индекс элемента
   * @return значение элемента
   * @throws ArrayIndexOutOfBoundsException если нет элемента с таким индексом
   */
  operator fun get(idx: Int): T? {
    TODO("Реализовать")
  }
}