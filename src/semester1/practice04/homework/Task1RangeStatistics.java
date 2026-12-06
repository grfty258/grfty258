package semester1.practice04.homework;
import java.util.Scanner;
public class Task1RangeStatistics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.println("=== АНАЛИЗАТОР ДИАПАЗОНА ЧИСЕЛ ===");

        // 1. Валидация ввода с использованием цикла do-while
        do {
            System.out.print("Введите число N (N > 0): ");
            n = scanner.nextInt();
            if (n <= 0) {
                System.out.println("Ошибка: N должно быть больше 0!");
            }
        } while (n <= 0);

        int totalSum = 0;
        int evenSum = 0;
        int oddSum = 0;
        int evenCount = 0;
        int oddCount = 0;

        // 2. Расчет статистики в цикле for от 1 до N
        for (int i = 1; i <= n; i++) {
            totalSum += i;
            if (i % 2 == 0) {
                evenSum += i;
                evenCount++;
            } else {
                oddSum += i;
                oddCount++;
            }
        }

        // 3. Вычисление среднего арифметического с явным приведением типа (double)
        double average = (double) totalSum / n;

        // 4. Форматированный вывод результатов
        System.out.println("\n--- РЕЗУЛЬТАТЫ ДЛЯ ДИАПАЗОНА [1 .. " + n + "] ---");
        System.out.println("Общая сумма чисел:       " + totalSum);
        System.out.println("Сумма четных чисел:      " + evenSum + " (количество: " + evenCount + ")");
        System.out.println("Сумма нечетных чисел:    " + oddSum + " (количество: " + oddCount + ")");
        System.out.printf("Среднее арифметическое:   %.2f\n", average);
        System.out.println("=========================================");

        scanner.close();
    }
}
