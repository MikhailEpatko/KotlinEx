/**
 * SUPPORTED - список поддерживаемых вашим сервером протолов.
 *  requested - протокол, о поддержке которого спрашивает пользователь.
 *  Нужно вычислить isSupported (тип Boolean), чтобы код вывел в консоль ответ:
 *  поддерживается ли вашим сервером запрошенный пользователем протокол.
 */
fun main() {
  val SUPPORTED = setOf("HTTP", "HTTPS", "FTP")
  val requested = "smtp"
  val isSupported = TODO() // Write your code here
  println("Support for $requested: $isSupported")
}