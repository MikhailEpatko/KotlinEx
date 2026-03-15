/**
 *Эта программа считает кусочки пиццы (pizzaSlices). Кусочек - это 1/8 от целой пиццы.
 * Когда из кусочков набирается целая пицца, программа должна вывести соотуветствующее сообщение в консоль.
 * Беда в том, что программу писал индус, которому платили за количество написанных строк кода.
 * Программа написана некрасиво: в ней слишком много повторяющегося кода, её сложно читать и поддерживать.
 * Нужно сделать рефакторинг:
 * Переписать код с использованием цикла while.
 * То, что программа выводит в консоль, не должно измениться.
 */
fun main() {
  var pizzaSlices = 0
  // Start refactoring here
  pizzaSlices++
  println("There's only $pizzaSlices slice/s of pizza :(")
  pizzaSlices++
  println("There's only $pizzaSlices slice/s of pizza :(")
  pizzaSlices++
  println("There's only $pizzaSlices slice/s of pizza :(")
  pizzaSlices++
  println("There's only $pizzaSlices slice/s of pizza :(")
  pizzaSlices++
  println("There's only $pizzaSlices slice/s of pizza :(")
  pizzaSlices++
  println("There's only $pizzaSlices slice/s of pizza :(")
  pizzaSlices++
  println("There's only $pizzaSlices slice/s of pizza :(")
  pizzaSlices++
  // End refactoring here
  println("There are $pizzaSlices slices of pizza. Hooray! We have a whole pizza! :D")
}