/**
 * 1. Раскомментируйте код и дополните абстрактный класс Device, чтобы дочерний класс Light мог успешно компилироваться.
 *
 * 2. По аналогии с классом Light, создайте еще один дочерний класс Thermostat, который наследуется от класса Device
 * и реализует функции turnOn() и turnOff().
 *
 * 3. Добавьте в класс Thermostat ещё одну функцию под названием adjustTemperature(), которая принимает на вход
 * значение температуры и возвращает строку: "$name set to $temperature°C.".
 *
 * Тесты: Ex038Test
 */
@Suppress("ktlint:standard:filename")
abstract class Device

// class Light(name: String) : Device(name) {
//
//  override fun turnOn(): String {
//    return "$name is now ON."
//  }
//
//  override fun turnOff(): String {
//    return "$name is now OFF."
//  }
//
//  fun adjustBrightness(level: Int): String {
//    return "Adjusting $name brightness to $level%."
//  }
// }

class Thermostat