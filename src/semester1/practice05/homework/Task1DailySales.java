package semester1.practice05.homework;

import java.util.Scanner;

public class Task1DailySales {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] days = {"Понеділок", "Вівторок", "Середа", "Четвер", "П'ятниця", "Субота", "Неділя"};
        double[] sales = new double[7];

        System.out.println("=== ФІНАНСОВИЙ ЗВІТ КАВ'ЯРНІ ЗА ТИЖДЕНЬ ===");

        // 1. Ввод данных через цикл for
        for (int i = 0; i < days.length; i++) {
            System.out.print("Введіть виторг за " + days[i] + " (грн): ");
            sales[i] = scanner.nextDouble();
        }

        // 2. Расчет общей суммы, минимума и максимума
        double totalSales = 0;
        double maxSale = sales[0];
        double minSale = sales[0];
        int maxIndex = 0;
        int minIndex = 0;

        for (int i = 0; i < sales.length; i++) {
            totalSales += sales[i];
            if (sales[i] > maxSale) {
                maxSale = sales[i];
                maxIndex = i;
            }
            if (sales[i] < minSale) {
                minSale = sales[i];
                minIndex = i;
            }
        }

        double averageSales = totalSales / sales.length;

        // 3. Вывод результатов
        System.out.println("\n---------------- ПІДСУМКИ ----------------");
        System.out.printf("Загальний тижневий виторг: %.2f грн\n", totalSales);
        System.out.printf("Середній виторг на день:    %.2f грн\n", averageSales);
        System.out.println("Найкращий день:            " + days[maxIndex] + " (" + maxSale + " грн)");
        System.out.println("Найгірший день:            " + days[minIndex] + " (" + minSale + " грн)");

        System.out.println("\nДні з виторгом вище середнього:");
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > averageSales) {
                System.out.printf("- %s: %.2f грн\n", days[i], sales[i]);
            }
        }
        System.out.println("==========================================");

        scanner.close();
    }
}