package semester1.practice11.homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Practice11 {

    public static void main(String[] args) {
        System.out.println("ПРАКТИЧНА РОБОТА №11\n");

        System.out.println("--- Блок 1: Типи-обгортки та аналіз пам'яті ---");
        inspectIntegerCache();
        parseAndFindExtremes();

        System.out.println("\n--- Блок 2: Динамічний ріст ArrayList ---");
        CustomCapacityEmulator emulator = new CustomCapacityEmulator();
        for (int i = 1; i <= 35; i++) {
            emulator.add("Елемент-" + i);
        }
        System.out.printf("Після додавання 35 елементів: size = %d, capacity = %d%n",
                emulator.size(), emulator.getCapacity());
        emulator.trimToSize();
        System.out.printf("Після trimToSize(): capacity = %d%n", emulator.getCapacity());

        System.out.println("\n--- Блок 3: Перевірка ітератора та видалення ---");
        ArrayList<String> logs = new ArrayList<>(Arrays.asList(
                "INFO: Start", "CORRUPTED_PACKET", "ERROR: Database connection failed",
                "CORRUPTED_PACKET", "INFO: Finish"
        ));

        demonstrateFailFast(logs);
        purgeCorruptedLogsSafely(logs, "CORRUPTED");
        System.out.println("Чистий список логів: " + logs);

        System.out.println("\n--- Блок 4: Порівняння швидкодії та subList ---");
        runBenchmarkAndSubListDemo();

        System.out.println("\n--- Блок 5: Обробка списку об'єктів ---");
        ArrayList<StalkerItem> backpack = new ArrayList<>();
        backpack.add(new StalkerItem("Компас", 45000, 32.0));
        backpack.add(new StalkerItem("Фоняча Пустушка", 0, 92.0));
        backpack.add(new StalkerItem("Крівник", 18500, 26.0));
        backpack.add(new StalkerItem("Аномальний Шлак", 1200, 135.4));
        backpack.add(new StalkerItem("Виверт", 11000, 18.0));

        System.out.println("Початковий рюкзак: " + backpack);
        cleanRadioactiveItems(backpack, 50.0);
        System.out.println("Очищений рюкзак: " + backpack);
        System.out.println("Загальна вартість хабару: " + calculateTotalCost(backpack) + " крб");
    }

    public static void inspectIntegerCache() {
        Integer a = Integer.valueOf(100);
        Integer b = Integer.valueOf(100);
        Integer x = Integer.valueOf(200);
        Integer y = Integer.valueOf(200);

        System.out.println("Число 100 (в кеші): (a == b) -> " + (a == b) + ", equals -> " + a.equals(b));
        System.out.println("Число 200 (поза кешем): (x == y) -> " + (x == y) + ", equals -> " + x.equals(y));
    }

    public static void parseAndFindExtremes() {
        String[] rawData = {"145", "-30", "ERR_404", "980", "2147483647", "-85"};
        ArrayList<Integer> numbers = new ArrayList<>();

        for (String raw : rawData) {
            try {
                numbers.add(Integer.parseInt(raw.trim()));
            } catch (NumberFormatException e) {
                // Пропускаємо некоректні дані
            }
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (Integer num : numbers) {
            if (num < min) min = num;
            if (num > max) max = num;
        }

        System.out.println("Розпарсені числа: " + numbers);
        System.out.println("Мінімум: " + min + ", Максимум: " + max);
    }

    public static void demonstrateFailFast(ArrayList<String> logs) {
        try {
            for (String log : logs) {
                if (log.contains("CORRUPTED")) {
                    logs.remove(log);
                }
            }
        } catch (Exception e) {
            System.out.println("Перехоплено ConcurrentModificationException при прямому видаленні у for-each!");
        }
    }

    public static void purgeCorruptedLogsSafely(ArrayList<String> logs, String keyword) {
        Iterator<String> iterator = logs.iterator();
        while (iterator.hasNext()) {
            String current = iterator.next();
            if (current != null && current.contains(keyword)) {
                iterator.remove();
            }
        }
    }

    public static void runBenchmarkAndSubListDemo() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        java.util.LinkedList<Integer> linkedList = new java.util.LinkedList<>();

        long start = System.nanoTime();
        for (int i = 0; i < 20000; i++) {
            arrayList.add(0, i);
        }
        long arrayListTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < 20000; i++) {
            linkedList.add(0, i);
        }
        long linkedListTime = System.nanoTime() - start;

        System.out.printf("Час вставки 20k елементів на початок:%n  ArrayList: %.2f мс%n  LinkedList: %.2f мс%n",
                arrayListTime / 1e6, linkedListTime / 1e6);

        ArrayList<Integer> sample = new ArrayList<>(Arrays.asList(45, 12, 89, 3, 22, 67));
        java.util.Collections.sort(sample);
        System.out.println("Відсортований список: " + sample);

        java.util.List<Integer> sub = sample.subList(1, 4);
        System.out.println("Зріз subList(1, 4): " + sub);
        sub.set(0, 999);
        System.out.println("Оригінальний список після зміни в subList: " + sample);
    }

    public static void cleanRadioactiveItems(ArrayList<StalkerItem> items, double maxRad) {
        Iterator<StalkerItem> iterator = items.iterator();
        while (iterator.hasNext()) {
            StalkerItem item = iterator.next();
            if (item.getRadiation() > maxRad || item.getCost() <= 0) {
                iterator.remove();
            }
        }
    }

    public static int calculateTotalCost(ArrayList<StalkerItem> items) {
        int total = 0;
        for (StalkerItem item : items) {
            total += item.getCost();
        }
        return total;
    }
}

class CustomCapacityEmulator {
    private Object[] elementData = new Object[10];
    private int size = 0;

    public void add(Object element) {
        if (size == elementData.length) {
            int newCapacity = elementData.length + (elementData.length >> 1);
            Object[] newBuffer = new Object[newCapacity];
            System.arraycopy(elementData, 0, newBuffer, 0, size);
            elementData = newBuffer;
        }
        elementData[size++] = element;
    }

    public int size() {
        return size;
    }

    public int getCapacity() {
        return elementData.length;
    }

    public void trimToSize() {
        if (size < elementData.length) {
            Object[] trimmed = new Object[size];
            System.arraycopy(elementData, 0, trimmed, 0, size);
            elementData = trimmed;
        }
    }
}

class StalkerItem {
    private final String name;
    private final int cost;
    private final double radiation;

    public StalkerItem(String name, int cost, double radiation) {
        this.name = name;
        this.cost = cost;
        this.radiation = radiation;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    public double getRadiation() {
        return radiation;
    }

    @Override
    public String toString() {
        return String.format("%s (%d крб, %.1f мкЗв/год)", name, cost, radiation);
    }
}
