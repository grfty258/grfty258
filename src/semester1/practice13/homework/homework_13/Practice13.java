package semester1.practice13.homework.homework_13;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Practice13 {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИЧНА РОБОТА №13: HASHMAP ===");

        task1();
        task2();
        task3();
        task4();
        task5();
        task6();

        task7();
        task8();
        task9();
        task10();
        task11();
        task12();

        task13();
        task14();
        task15();
        task16();
        task17();
        task18();

        task19();
        task20();
        task21();
        task22();
        task23();
        task24();

        task25();
        task26();
        task27();
        task28();
        task29();
        task30();
    }

    private static void task1() {
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380501112233");
        phoneBook.put("Анна", "+380672223344");
        phoneBook.put("Максим", "+380933334455");
        phoneBook.put("Ірина", "+380664445566");

        System.out.println("1. Анна: " + phoneBook.get("Анна"));
        System.out.println("   Тарас: " + phoneBook.get("Тарас"));
        phoneBook.put("Олег", "+380509998877");
        phoneBook.remove("Максим");
        System.out.println("   Розмір: " + phoneBook.size() + ", база: " + phoneBook);
    }

    private static void task2() {
        HashMap<String, Double> rates = new HashMap<>();
        rates.put("USD", 41.2);
        rates.put("EUR", 44.8);
        rates.put("GBP", 52.1);

        double usd = 100.0;
        if (rates.containsKey("USD")) {
            System.out.println("2. 100 USD = " + (usd * rates.get("USD")) + " грн");
        }
        System.out.println("   PLN: " + rates.getOrDefault("PLN", 0.0));
        System.out.println("   Є курс 44.8: " + rates.containsValue(44.8));
    }

    private static void task3() {
        HashMap<String, String> settings = new HashMap<>();
        settings.put("theme", "dark");
        settings.put("lang", "uk");

        settings.putIfAbsent("theme", "light");
        settings.putIfAbsent("fontSize", "14");
        settings.replace("lang", "en");
        settings.replace("missingKey", "123");
        System.out.println("3. Налаштування: " + settings);
    }

    private static void task4() {
        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("code", "код");
        dict.put("data", "дані");
        dict.put("key", "ключ");
        dict.put("value", "значення");

        String word = "  BOOK  ";
        String key = word.trim().toLowerCase();
        System.out.println("4. Переклад BOOK: " + dict.getOrDefault(key, "Переклад не знайдено"));
    }

    private static void task5() {
        HashMap<String, String> users = new HashMap<>();
        users.put("admin", "12345");
        users.put("alex", "qwerty");
        users.put("kate", "java2026");
        users.put("dev", "root");

        String login = "alex";
        String pass = "qwerty";
        if (!users.containsKey(login)) {
            System.out.println("5. Користувача не знайдено");
        } else if (users.get(login).equals(pass)) {
            System.out.println("5. Вхід успішний");
        } else {
            System.out.println("5. Невірний пароль");
        }
    }

    private static void task6() {
        HashMap<String, Integer> bonuses = new HashMap<>();
        bonuses.put("Олена", bonuses.getOrDefault("Олена", 0) + 50);
        bonuses.put("Олена", bonuses.getOrDefault("Олена", 0) + 30);

        int current = bonuses.getOrDefault("Олена", 0);
        if (current >= 40) {
            bonuses.put("Олена", current - 40);
        }
        System.out.println("6. Бонуси Олени: " + bonuses.get("Олена"));
    }

    private static void task7() {
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 95);
        grades.put("SQL", 88);
        grades.put("Git", 100);
        grades.put("Linux", 86);
        grades.put("Math", 90);

        System.out.println("7. Ключі: " + grades.keySet());
        int sum = 0;
        for (int g : grades.values()) {
            sum = sum + g;
        }
        System.out.println("   Середній бал: " + ((double) sum / grades.size()));
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println("   " + entry.getKey() + ": " + entry.getValue());
        }
    }

    private static void task8() {
        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Борщ", 145.0);
        menu.put("Вареники", 130.0);
        menu.put("Стейк", 420.0);
        menu.put("Салат", 160.0);
        menu.put("Узвар", 45.0);
        menu.put("Сирники", 125.0);

        String maxItem = "";
        double maxPrice = 0.0;
        String minItem = "";
        double minPrice = 999999.0;
        double sum = 0.0;

        for (Map.Entry<String, Double> entry : menu.entrySet()) {
            double price = entry.getValue();
            sum = sum + price;
            if (price > maxPrice) {
                maxPrice = price;
                maxItem = entry.getKey();
            }
            if (price < minPrice) {
                minPrice = price;
                minItem = entry.getKey();
            }
        }
        System.out.println("8. Макс: " + maxItem + " (" + maxPrice + "), мін: " + minItem + " (" + minPrice + "), сер: " + (sum / menu.size()));
    }

    private static void task9() {
        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Хліб", 30.0);
        prices.put("Сир", 180.0);
        prices.put("Кава", 120.0);

        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            entry.setValue(entry.getValue() * 1.10);
        }
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            entry.setValue(entry.getValue() * 0.95);
        }
        System.out.println("9. Ціни після змін: " + prices);
    }

    private static void task10() {
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Кабель", 15);
        stock.put("Роутер", 0);
        stock.put("Флешка", 8);
        stock.put("Адаптер", 0);

        try {
            for (String key : stock.keySet()) {
                if (stock.get(key) == 0) {
                    stock.remove(key);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("10. Зловили ConcurrentModificationException у for-each");
        }

        Iterator it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = (Map.Entry<String, Integer>) it.next();
            if (entry.getValue() <= 0) {
                it.remove();
            }
        }
        System.out.println("    Склад після видалення через Iterator: " + stock);
    }

    private static void task11() {
        HashMap<String, Integer> results = new HashMap<>();
        results.put("Іваненко", 85);
        results.put("Петренко", 54);
        results.put("Сидоренко", 92);
        results.put("Коваленко", 60);
        results.put("Ткаченко", 48);

        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> entry : results.entrySet()) {
            if (entry.getValue() >= 60) {
                passed.put(entry.getKey(), entry.getValue());
            }
        }
        System.out.println("11. Склали (>=60): " + passed);
    }

    private static void task12() {
        HashMap<String, String> countryByCity = new HashMap<>();
        countryByCity.put("Київ", "Україна");
        countryByCity.put("Львів", "Україна");
        countryByCity.put("Варшава", "Польща");
        countryByCity.put("Краків", "Польща");
        countryByCity.put("Берлін", "Німеччина");

        ArrayList<String> ukraineCities = new ArrayList<>();
        for (Map.Entry<String, String> entry : countryByCity.entrySet()) {
            if ("Україна".equals(entry.getValue())) {
                ukraineCities.add(entry.getKey());
            }
        }
        System.out.println("12. Міста України: " + ukraineCities);
    }

    private static void task13() {
        String text = "Java це мова і Java це інструмент і Java це круто";
        String[] words = text.toLowerCase().split(" ");
        HashMap<String, Integer> count = new HashMap<>();
        for (String w : words) {
            count.put(w, count.getOrDefault(w, 0) + 1);
        }
        System.out.println("13. Частота слів: " + count);
    }

    private static void task14() {
        String a = "listen";
        String b = "silent";
        HashMap<Character, Integer> mapA = new HashMap<>();
        HashMap<Character, Integer> mapB = new HashMap<>();

        for (char c : a.toLowerCase().toCharArray()) {
            if (c != ' ') {
                mapA.put(c, mapA.getOrDefault(c, 0) + 1);
            }
        }
        for (char c : b.toLowerCase().toCharArray()) {
            if (c != ' ') {
                mapB.put(c, mapB.getOrDefault(c, 0) + 1);
            }
        }
        System.out.println("14. listen та silent анаграми: " + mapA.equals(mapB));
    }

    private static void task15() {
        ArrayList<String> votes = new ArrayList<>(List.of(
                "Анна", "Богдан", "Анна", "Вікторія", "Анна", "Богдан",
                "Анна", "Вікторія", "Богдан", "Анна", "Богдан", "Анна"
        ));
        HashMap<String, Integer> tally = new HashMap<>();
        for (String name : votes) {
            tally.put(name, tally.getOrDefault(name, 0) + 1);
        }
        System.out.println("15. Голоси: " + tally);
    }

    private static void task16() {
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};
        HashMap<String, Double> totals = new HashMap<>();

        for (int i = 0; i < categories.length; i++) {
            totals.put(categories[i], totals.getOrDefault(categories[i], 0.0) + amounts[i]);
        }
        System.out.println("16. Суми по категоріях: " + totals);
    }

    private static void task17() {
        HashMap<String, Integer> whA = new HashMap<>();
        whA.put("Ноутбук", 5);
        whA.put("Мишка", 20);

        HashMap<String, Integer> whB = new HashMap<>();
        whB.put("Мишка", 15);
        whB.put("Монітор", 4);

        HashMap<String, Integer> merged = new HashMap<>(whA);
        for (Map.Entry<String, Integer> entry : whB.entrySet()) {
            merged.put(entry.getKey(), merged.getOrDefault(entry.getKey(), 0) + entry.getValue());
        }
        System.out.println("17. Об'єднаний склад: " + merged);
    }

    private static void task18() {
        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Ноутбук", 3);
        warehouse.put("Мишка", 10);

        HashMap<String, Integer> order = new HashMap<>();
        order.put("Ноутбук", 2);
        order.put("Мишка", 4);

        boolean ok = true;
        for (Map.Entry<String, Integer> entry : order.entrySet()) {
            if (warehouse.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                ok = false;
            }
        }
        if (ok) {
            for (Map.Entry<String, Integer> entry : order.entrySet()) {
                warehouse.put(entry.getKey(), warehouse.get(entry.getKey()) - entry.getValue());
            }
        }
        System.out.println("18. Замовлення виконано=" + ok + ", залишки: " + warehouse);
    }

    private static class StudentItem {
        private final String id;
        private final String name;
        private double gpa;

        StudentItem(String id, String name, double gpa) {
            this.id = id;
            this.name = name;
            this.gpa = gpa;
        }

        @Override
        public String toString() {
            return name + "(" + gpa + ")";
        }
    }

    private static void task19() {
        HashMap<String, StudentItem> registry = new HashMap<>();
        registry.put("ST-101", new StudentItem("ST-101", "Іван", 82.0));
        registry.put("ST-102", new StudentItem("ST-102", "Олена", 75.0));
        registry.put("ST-103", new StudentItem("ST-103", "Максим", 55.0));

        if (registry.containsKey("ST-102")) {
            registry.get("ST-102").gpa = 89.5;
        }

        Iterator it = registry.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, StudentItem> entry = (Map.Entry<String, StudentItem>) it.next();
            if (entry.getValue().gpa < 60.0) {
                it.remove();
            }
        }
        System.out.println("19. Реєстр студентів: " + registry);
    }

    private static final class MapPoint {
        private final int x;
        private final int y;

        MapPoint(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof MapPoint)) {
                return false;
            }
            MapPoint other = (MapPoint) o;
            return x == other.x && y == other.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    private static void task20() {
        HashMap<MapPoint, String> cells = new HashMap<>();
        cells.put(new MapPoint(0, 0), "Ліс");
        cells.put(new MapPoint(1, 2), "Річка");
        cells.put(new MapPoint(2, 3), "Місто");
        System.out.println("20. Клітинка (2,3): " + cells.get(new MapPoint(2, 3)));
    }

    private static class SimpleConfig {
        private final HashMap<String, String> params = new HashMap<>();

        public void setParam(String key, String value) {
            if (key != null && !key.isEmpty()) {
                params.put(key, value);
            }
        }

        public String getParam(String key, String def) {
            return params.getOrDefault(key, def);
        }

        public HashMap<String, String> getParamsCopy() {
            return new HashMap<>(params);
        }
    }

    private static void task21() {
        SimpleConfig cfg = new SimpleConfig();
        cfg.setParam("host", "localhost");
        HashMap<String, String> copy = cfg.getParamsCopy();
        copy.clear();
        System.out.println("21. Оригінал після copy.clear(): " + cfg.getParam("host", "none"));
    }

    private static class ShopProduct {
        private final String sku;
        private final String title;
        private final double price;

        ShopProduct(String sku, String title, double price) {
            this.sku = sku;
            this.title = title;
            this.price = price;
        }
    }

    private static class ShopCatalog {
        private final HashMap<String, ShopProduct> items = new HashMap<>();

        public void add(ShopProduct p) {
            if (!items.containsKey(p.sku)) {
                items.put(p.sku, p);
            }
        }

        public void removeAbove(double maxPrice) {
            Iterator it = items.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, ShopProduct> entry = (Map.Entry<String, ShopProduct>) it.next();
                if (entry.getValue().price > maxPrice) {
                    it.remove();
                }
            }
        }
    }

    private static void task22() {
        ShopCatalog catalog = new ShopCatalog();
        catalog.add(new ShopProduct("S1", "Книга", 400.0));
        catalog.add(new ShopProduct("S2", "Ноутбук", 30000.0));
        catalog.removeAbove(5000.0);
        System.out.println("22. Товарів після фільтрації: " + catalog.items.size());
    }

    private static abstract class BaseFigure {
        abstract double area();
    }

    private static class RoundFigure extends BaseFigure {
        private final double r;

        RoundFigure(double r) {
            this.r = r;
        }

        @Override
        double area() {
            return Math.PI * r * r;
        }
    }

    private static class BoxFigure extends BaseFigure {
        private final double w;
        private final double h;

        BoxFigure(double w, double h) {
            this.w = w;
            this.h = h;
        }

        @Override
        double area() {
            return w * h;
        }
    }

    private static void task23() {
        HashMap<String, BaseFigure> figures = new HashMap<>();
        figures.put("F1", new RoundFigure(3.0));
        figures.put("F2", new BoxFigure(4.0, 5.0));

        double total = 0.0;
        for (BaseFigure f : figures.values()) {
            total = total + f.area();
        }
        System.out.println("23. Сумарна площа фігур: " + total);
    }

    private interface ActionCmd {
        void run();
    }

    private static void task24() {
        HashMap<String, ActionCmd> cmds = new HashMap<>();
        cmds.put("/help", () -> System.out.println("24. Команда /help"));
        cmds.put("/status", () -> System.out.println("24. Команда /status"));
        cmds.put("/version", () -> System.out.println("24. Команда /version"));

        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (String name : input) {
            ActionCmd cmd = cmds.get(name);
            if (cmd != null) {
                cmd.run();
            }
        }
    }

    private static void task25() {
        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        String group = "КН-11";
        if (!groups.containsKey(group)) {
            groups.put(group, new ArrayList<>());
        }
        groups.get(group).add("Андрій");
        groups.get(group).add("Марія");
        System.out.println("25. Групи: " + groups);
    }

    private static void task26() {
        HashMap<String, HashSet<String>> events = new HashMap<>();
        events.put("Meetup", new HashSet<>());
        events.put("Hackathon", new HashSet<>());

        events.get("Meetup").add("Іван");
        events.get("Meetup").add("Олена");
        events.get("Hackathon").add("Олена");
        events.get("Hackathon").add("Максим");

        HashSet<String> both = new HashSet<>(events.get("Meetup"));
        both.retainAll(events.get("Hackathon"));
        System.out.println("26. Спільні учасники: " + both);
    }

    private static class VecItem {
        private final double x;
        private final double y;

        VecItem(double x, double y) {
            this.x = x;
            this.y = y;
        }

        double len() {
            return Math.sqrt(x * x + y * y);
        }
    }

    private static void task27() {
        HashMap<String, VecItem> vectors = new HashMap<>();
        vectors.put("v1", new VecItem(3, 4));
        vectors.put("v2", new VecItem(5, 12));

        HashMap<String, Double> lengths = new HashMap<>();
        for (Map.Entry<String, VecItem> entry : vectors.entrySet()) {
            lengths.put(entry.getKey(), entry.getValue().len());
        }
        System.out.println("27. Довжини векторів: " + lengths);
    }

    private static class TxItem {
        private final String client;
        private final double amount;

        TxItem(String client, double amount) {
            this.client = client;
            this.amount = amount;
        }
    }

    private static void task28() {
        ArrayList<TxItem> txs = new ArrayList<>();
        txs.add(new TxItem("Клієнт_А", 1000.0));
        txs.add(new TxItem("Клієнт_А", -300.0));
        txs.add(new TxItem("Клієнт_Б", 2500.0));

        HashMap<String, Double> balances = new HashMap<>();
        for (TxItem tx : txs) {
            balances.put(tx.client, balances.getOrDefault(tx.client, 0.0) + tx.amount);
        }
        System.out.println("28. Баланси клієнтів: " + balances);
    }

    private static void task29() {
        HashMap<String, Integer> inv = new HashMap<>();
        inv.put("Wood", 5);
        inv.put("Iron", 3);

        if (inv.getOrDefault("Iron", 0) >= 2 && inv.getOrDefault("Wood", 0) >= 1) {
            inv.put("Iron", inv.get("Iron") - 2);
            inv.put("Wood", inv.get("Wood") - 1);
        }
        System.out.println("29. Інвентар після крафту: " + inv);
    }

    private static void task30() {
        HashMap<String, Integer> tags = new HashMap<>();
        tags.put("java", 2);
        tags.put("hashmap", 1);

        Iterator it = tags.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = (Map.Entry<String, Integer>) it.next();
            if (entry.getValue() < 2) {
                it.remove();
            }
        }
        System.out.println("30. Готово! Фінальні теги: " + tags);
    }
}