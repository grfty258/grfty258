package semester1.practice04.homework;
import java.util.Scanner;
public class Task2DigitAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== АНАЛИЗАТОР РАЗРЯДОВ ЧИСЛА ===");
        System.out.print("Введите положительное целое число: ");
        int number = scanner.nextInt();

        int originalNumber = number;
        int temp = number;

        int digitCount = 0;
        int digitSum = 0;
        int maxDigit = 0;
        int reversedNumber = 0;

        // Обработка разрядов числа с помощью цикла while
        while (temp > 0) {
            int digit = temp % 10; // Получение последней цифры

            digitCount++;
            digitSum += digit;

            if (digit > maxDigit) {
                maxDigit = digit;
            }

            reversedNumber = reversedNumber * 10 + digit; // Формирование реверсированного числа
            temp /= 10; // Удаление последней цифры
        }

        System.out.println("\n--- СТАТИСТИКА ЧИСЛА ---");
        System.out.println("Исходное число:     " + originalNumber);
        System.out.println("Количество цифр:    " + digitCount);
        System.out.println("Сумма цифр:         " + digitSum);
        System.out.println("Наибольшая цифра:   " + maxDigit);
        System.out.println("Перевернутое число: " + reversedNumber);

        // Проверка на палиндром
        if (originalNumber == reversedNumber) {
            System.out.println("Результат:         ✨ Это число является ПАЛИНДРОМОМ!");
        } else {
            System.out.println("Результат:         Это обычное число (не палиндром).");
        }
        System.out.println("================================");

        scanner.close();
    }
}