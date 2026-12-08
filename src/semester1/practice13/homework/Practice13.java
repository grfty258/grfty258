package semester1.practice13.homework;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

public class Practice13 {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИЧНА РОБОТА №13 ===\n");

        System.out.println("--- Блок 1: Основи HashMap ---");
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380971112233");
        phoneBook.put("Анна", "+380502223344");
        phoneBook.put("Максим", "+380633334455");
        phoneBook.put("Ірина", "+380934445566");

        System.out.println("Номер Анни: " + phoneBook.get("Анна"));
        System.out.println("Шукаємо Тараса: " + phoneBook.get("Тарас"));
        phoneBook.put("Олег", "+380979999999");
        phoneBook.remove("Максим");
        System.out.println("Розмір телефонної книги: " + phoneBook.size());

        HashMap<String, Double> rates = new HashMap<>();
        rates.put("USD", 41.2);
        rates.put("EUR", 44.8);
        rates.put("GBP", 52.1);
        System.out.printf("100 USD у гривнях: %.2f грн%n", convertToUah(rates, "USD", 100));

        System.out.println("\n--- Блок 2: Обхід HashMap та видалення через Iterator ---");
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Ноутбук", 5);
        stock.put("Мишка", 0);
        stock.put("Клавіатура", 12);
        stock.put("Монітор", 0);
        stock.put("Навушники", 3);

        Iterator it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = (Map.Entry<String, Integer>) it.next();
            if (entry.getValue() <= 0) {
                it.remove();
            }
        }
        System.out.println("Товари після видалення позицій з 0 залишком: " + stock);

        System.out.println("\n--- Блок 3: Частотний аналіз та анаграми ---");
        String text = "Java це мова і Java це інструмент і Java це круто";
        HashMap<String, Integer> wordCounts = new HashMap<>();
        for (String word : text.toLowerCase().split(" ")) {
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }
        System.out.println("Частота слів у тексті: " + wordCounts);

        System.out.println("Чи є 'listen' та 'silent' анаграмами: " + areAnagrams("listen", "silent"));

        System.out.println("\n--- Блок 4: HashMap та ООП ---");
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("theme", "dark");
        cfg.setParam("fontSize", "14");

        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();
        System.out.println("Розмір copy після clear(): " + copy.size());
        System.out.println("Тема в оригінальному ConfigManager: " + cfg.getParam("theme", "light"));

        HashMap<Point2D, String> mapCells = new HashMap<>();
        mapCells.put(new Point2D(1, 1), "Ліс");
        mapCells.put(new Point2D(2, 3), "Місто");
        System.out.println("Тип клітинки (2, 3): " + mapCells.get(new Point2D(2, 3)));

        System.out.println("\n--- Блок 5: Вкладені колекції та фінальний підсумок ---");
        HashMap<String, ArrayList<String>> studentGroups = new HashMap<>();
        addStudentToGroup(studentGroups, "КН-11", "Олексій");
        addStudentToGroup(studentGroups, "КН-11", "Марія");
        addStudentToGroup(studentGroups, "ІПЗ-12", "Дмитро");
        System.out.println("Студенти груп: " + studentGroups);

        runFinalSummary();
    }

    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) {
            System.out.println("Валюту " + currency + " не знайдено!");
            return 0.0;
        }
        return amount * rates.get(currency);
    }

    public static boolean areAnagrams(String a, String b) {
        return countChars(a).equals(countChars(b));
    }

    private static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> counts = new HashMap<>();
        for (char ch : text.toLowerCase().toCharArray()) {
            if (ch != ' ') {
                counts.put(ch, counts.getOrDefault(ch, 0) + 1);
            }
        }
        return counts;
    }

    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
        groups.get(groupName).add(studentName);
    }

    public static void runFinalSummary() {
        HashMap<String, Product> catalog = new HashMap<>();
        catalog.put("SKU-1", new Product("SKU-1", "Телевізор", 15000));
        catalog.put("SKU-2", new Product("SKU-2", "Мишка", 500));
        catalog.put("SKU-3", new Product("SKU-3", "Кабель", 150));

        HashMap<String, Integer> sales = new HashMap<>();
        sales.put("SKU-1", 2);
        sales.put("SKU-2", 0);
        sales.put("SKU-3", 10);

        var it = sales.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();
            }
        }
        double totalRevenue = 0;
        for (Map.Entry<String, Integer> entry : sales.entrySet()) {
            Product p = catalog.get(entry.getKey());
            if (p != null) {
                totalRevenue += p.getPrice() * entry.getValue();
            }
        }

        System.out.printf("Фінальний виторг від проданих товарів: %.2f грн%n", totalRevenue);
    }
}

class Point2D {
    private final int x;
    private final int y;

    public Point2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point2D point)) return false;
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}

class ConfigManager {
    private final HashMap<String, String> params = new HashMap<>();

    public void setParam(String key, String value) {
        if (key != null && !key.isBlank() && value != null) {
            params.put(key, value);
        }
    }

    public String getParam(String key, String defaultValue) {
        return params.getOrDefault(key, defaultValue);
    }

    public HashMap<String, String> getAllParamsCopy() {
        return new HashMap<>(params);
    }
}

class Product {
    private final String sku;
    private final String name;
    private final double price;

    public Product(String sku, String name, double price) {
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}