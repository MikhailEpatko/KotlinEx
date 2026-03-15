/**
 * 1. В интерфейсе Refundable добавьте функцию refund() для обработки возвратов платежей.
 * 2. В абстрактном классе PaymentMethod добавьте абстрактную функцию processPayment(),
 * которая принимает сумму и возвращает строку.
 * 3. Создайте класс CreditCard, реализующий интерфейс Refundable и абстрактный класс PaymentMethod.
 * В классе CreditCard добавьте реализации функций refund() и processPayment(), чтобы они возвращали следующие строки:
 *  - "Refunding $amount to the credit card."
 *  - "Processing credit card payment of $amount."
 *
 * Тесты: Ex040Test
 */
@Suppress("ktlint:standard:filename")
interface Refundable {
  // Write your code here
}

abstract class PaymentMethod(
  val name: String,
) {
  // Write your code here
}

class CreditCard // Write your code here