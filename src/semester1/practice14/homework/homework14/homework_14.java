package semester1.practice14.homework.homework14;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Properties;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BinaryOperator;

class homework14 {

    private enum OrderStatus {
        NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED
    }

    private enum Department {
        ENGINEERING, DESIGN, MARKETING
    }

    private enum Environment {
        DEV, STAGE, PROD
    }

    private static final class MutableKey {
        private String code;

        MutableKey(String code) {
            this.code = code;
        }

        void setCode(String code) {
            this.code = code;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof MutableKey)) {
                return false;
            }
            MutableKey other = (MutableKey) o;
            return Objects.equals(code, other.code);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(code);
        }

        @Override
        public String toString() {
            return "MutableKey(" + code + ")";
        }
    }

    private static final class Repository<K, V> {
        private final Map<K, V> storage = new LinkedHashMap<>();

        public void save(K id, V entity) {
            if (id != null && entity != null) {
                storage.put(id, entity);
            }
        }

        public V findById(K id) {
            return storage.get(id);
        }

        public boolean deleteById(K id) {
            return storage.remove(id) != null;
        }

        public Map<K, V> findAllSnapshot() {
            return new LinkedHashMap<>(storage);
        }
    }

    private static final class FrequencyCounter<T> {
        private final Map<T, Integer> counts = new HashMap<>();

        public void record(T item) {
            if (item != null) {
                counts.merge(item, 1, Integer::sum);
            }
        }

        public int getCount(T item) {
            return counts.getOrDefault(item, 0);
        }

        public T getMostFrequent() {
            T bestKey = null;
            int bestCount = -1;
            for (Map.Entry<T, Integer> entry : counts.entrySet()) {
                if (entry.getValue() > bestCount) {
                    bestCount = entry.getValue();
                    bestKey = entry.getKey();
                }
            }
            return bestKey;
        }

        public static <E extends Comparable<E>> TreeMap<E, Integer> toSortedMap(FrequencyCounter<E> counter) {
            return new TreeMap<>(counter.counts);
        }
    }

    private static final class SimpleLruCache<K, V> extends LinkedHashMap<K, V> {
        private final int maxCapacity;
        private int hits;
        private int misses;

        SimpleLruCache(int maxCapacity) {
            super(maxCapacity, 0.75f, true);
            this.maxCapacity = maxCapacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > maxCapacity;
        }

        public V fetch(K key) {
            V val = super.get(key);
            if (val != null) {
                hits++;
            } else {
                misses++;
            }
            return val;
        }

        public double getHitRate() {
            int total = hits + misses;
            if (total == 0) {
                return 0.0;
            }
            return (hits * 100.0) / total;
        }
    }

    private static final class ConfigHub {
        private final EnumMap<Environment, ConcurrentHashMap<String, String>> envMaps =
                new EnumMap<>(Environment.class);

        ConfigHub() {
            for (Environment env : Environment.values()) {
                envMaps.put(env, new ConcurrentHashMap<>());
            }
        }

        public void setConfig(Environment env, String key, String value) {
            if (env != null && key != null && value != null) {
                envMaps.get(env).put(key, value);
            }
        }

        public String getConfig(Environment env, String key, String fallback) {
            if (env == null || key == null) {
                return fallback;
            }
            return envMaps.get(env).getOrDefault(key, fallback);
        }

        public Properties exportAsProperties(Environment env) {
            Properties props = new Properties();
            if (env != null) {
                ConcurrentHashMap<String, String> src = envMaps.get(env);
                for (Map.Entry<String, String> entry : src.entrySet()) {
                    props.setProperty(entry.getKey(), entry.getValue());
                }
            }
            return props;
        }
    }

    private static <K, V> Map<V, List<K>> invertMap(Map<K, V> source) {
        Map<V, List<K>> result = new LinkedHashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            List<K> bucket = result.get(entry.getValue());
            if (bucket == null) {
                bucket = new ArrayList<>();
                result.put(entry.getValue(), bucket);
            }
            bucket.add(entry.getKey());
        }
        return result;
    }

    private static <K extends Comparable<K>, V> TreeMap<K, V> sortByKey(Map<K, V> input) {
        return new TreeMap<>(input);
    }

    private static <K extends Comparable<K>, V> K findMaxKey(Map<K, V> map) {
        K maxKey = null;
        for (K key : map.keySet()) {
            if (maxKey == null || key.compareTo(maxKey) > 0) {
                maxKey = key;
            }
        }
        return maxKey;
    }

    private static <K, V extends Number> double sumValues(Map<K, V> map) {
        double total = 0.0;
        for (V val : map.values()) {
            if (val != null) {
                total = total + val.doubleValue();
            }
        }
        return total;
    }

    private static <K, V extends Number> K findKeyWithMaxValue(Map<K, V> map) {
        K bestKey = null;
        double maxVal = Double.NEGATIVE_INFINITY;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                double v = entry.getValue().doubleValue();
                if (v > maxVal) {
                    maxVal = v;
                    bestKey = entry.getKey();
                }
            }
        }
        return bestKey;
    }

    private static void printNumericMap(Map<?, ? extends Number> map) {
        System.out.println("   NumericMap: " + map);
    }

    private static <K, V> void copyEntries(Map<? extends K, ? extends V> source, Map<? super K, ? super V> target) {
        for (Map.Entry<? extends K, ? extends V> entry : source.entrySet()) {
            target.put(entry.getKey(), entry.getValue());
        }
    }

    private static <K, V> Map<K, V> mergeMaps(Map<K, V> first, Map<K, V> second, BinaryOperator<V> resolver) {
        Map<K, V> result = new LinkedHashMap<>(first);
        for (Map.Entry<K, V> entry : second.entrySet()) {
            result.merge(entry.getKey(), entry.getValue(), resolver);
        }
        return result;
    }

    private static int[] twoSumNaive(int[] nums, int target, int[] opsCounter) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                opsCounter[0]++;
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    private static int[] twoSumFast(int[] nums, int target, int[] opsCounter) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            opsCounter[0]++;
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    private static boolean areAnagrams(String a, String b) {
        if (a == null || b == null) {
            return false;
        }
        String s1 = a.toLowerCase().replace(" ", "");
        String s2 = b.toLowerCase().replace(" ", "");
        if (s1.length() != s2.length()) {
            return false;
        }
        HashMap<Character, Integer> freq = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            int cur = freq.getOrDefault(c, 0);
            if (cur == 0) {
                return false;
            }
            freq.put(c, cur - 1);
        }
        for (int count : freq.values()) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    private static long fibNaive(int n, long[] calls) {
        calls[0]++;
        if (n <= 1) {
            return n;
        }
        return fibNaive(n - 1, calls) + fibNaive(n - 2, calls);
    }

    private static long fibMemo(int n, Map<Integer, Long> cache, long[] calls) {
        calls[0]++;
        if (n <= 1) {
            return n;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }
        long res = fibMemo(n - 1, cache, calls) + fibMemo(n - 2, cache, calls);
        cache.put(n, res);
        return res;
    }

    private static Character findFirstUniqueChar(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        LinkedHashMap<Character, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
    }

    private static Map<String, List<String>> groupAnagrams(List<String> words) {
        HashMap<String, List<String>> groups = new HashMap<>();
        for (String w : words) {
            char[] chars = w.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(w);
        }
        return groups;
    }

    private static void task1() {
        String[] cities = {"Київ", "Львів", "Одеса", "Дніпро", "Харків", "Вінниця"};
        int[] pop = {2950, 720, 1010, 980, 1420, 370};

        Map<String, Integer> hashMap = new HashMap<>();
        Map<String, Integer> linkedMap = new LinkedHashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();

        for (int i = 0; i < cities.length; i++) {
            hashMap.put(cities[i], pop[i]);
            linkedMap.put(cities[i], pop[i]);
            treeMap.put(cities[i], pop[i]);
        }

        System.out.println("1. HashMap: " + hashMap);
        System.out.println("   LinkedHashMap: " + linkedMap);
        System.out.println("   TreeMap: " + treeMap);
    }

    private static void task2() {
        LinkedHashMap<String, Double> items = new LinkedHashMap<>();
        items.put("Ноутбук", 28500.0);
        items.put("Мишка", 950.0);
        items.put("Клавіатура", 1800.0);
        items.put("Монітор", 8400.0);
        items.put("Кабель", 250.0);

        System.out.println("2. Ключі: " + items.keySet());
        double sum = 0.0;
        for (double price : items.values()) {
            sum = sum + price;
        }

        String maxName = "";
        double maxPrice = -1.0;
        for (Map.Entry<String, Double> entry : items.entrySet()) {
            if (entry.getValue() > maxPrice) {
                maxPrice = entry.getValue();
                maxName = entry.getKey();
            }
        }
        boolean isMap = ((Object) items) instanceof Map;
        System.out.println("   Сума: " + sum + ", найдорожчий: " + maxName + " (" + maxPrice + "), instanceof Map=" + isMap);
    }

    private static void task3() {
        Map<String, String> accessMap = new LinkedHashMap<>(16, 0.75f, true);
        accessMap.put("home", "/home");
        accessMap.put("catalog", "/catalog");
        accessMap.put("cart", "/cart");
        accessMap.put("profile", "/profile");
        System.out.println("3. До доступу: " + accessMap.keySet());

        accessMap.get("home");
        accessMap.get("catalog");
        System.out.println("   Після get(home), get(catalog): " + accessMap.keySet());
    }

    private static void task4() {
        SimpleLruCache<Integer, String> cache = new SimpleLruCache<>(3);
        cache.put(1, "One");
        cache.put(2, "Two");
        cache.put(3, "Three");
        cache.get(1);
        cache.put(4, "Four");
        System.out.println("4. LRU після додавання 4 (витіснився 2): " + cache);
    }

    private static void task5() {
        NavigableMap<Integer, String> timeline = new TreeMap<>();
        timeline.put(1995, "Java 1.0");
        timeline.put(2004, "Java 5 (Generics)");
        timeline.put(2014, "Java 8 (Lambdas)");
        timeline.put(2018, "Java 11 LTS");
        timeline.put(2021, "Java 17 LTS");
        timeline.put(2023, "Java 21 LTS");

        System.out.println("5. Перший: " + timeline.firstKey() + ", останній: " + timeline.lastKey());
        System.out.println("   floor(2015)=" + timeline.floorKey(2015) + ", ceiling(2015)=" + timeline.ceilingKey(2015));
        System.out.println("   Зріз 2004..2021: " + timeline.subMap(2004, true, 2021, true));
    }

    private static void task6() {
        TreeMap<Integer, String> leaders = new TreeMap<>(Collections.reverseOrder());
        leaders.put(1200, "Олег");
        leaders.put(2400, "Анна");
        leaders.put(1800, "Максим");
        leaders.put(950, "Іра");
        leaders.put(2100, "Денис");
        System.out.println("6. Лідери (спадання): " + leaders);
        System.out.println("   Діапазон 2000..1500: " + leaders.subMap(2000, true, 1500, true));

        TreeMap<String, Integer> byLen = new TreeMap<>(
                Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())
        );
        byLen.put("go", 1);
        byLen.put("java", 2);
        byLen.put("ruby", 3);
        byLen.put("c", 4);
        System.out.println("   За довжиною і алфавітом: " + byLen);
    }

    private static void task7() {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Анна", 85);
        scores.put("Богдан", 78);
        scores.put("Віра", 92);
        scores.put("Гліб", 70);

        System.out.println("7. Анна=" + scores.getOrDefault("Анна", 0) + ", Невідомий=" + scores.getOrDefault("Невідомий", 0));
        scores.putIfAbsent("Богдан", 100);
        scores.putIfAbsent("Дар'я", 80);

        HashMap<String, ArrayList<Integer>> studentGrades = new HashMap<>();
        studentGrades.computeIfAbsent("Анна", k -> new ArrayList<>()).add(90);
        studentGrades.computeIfAbsent("Анна", k -> new ArrayList<>()).add(95);

        scores.replaceAll((k, v) -> Math.min(100, v + 5));
        System.out.println("   Після +5 балів: " + scores + ", списки: " + studentGrades);
    }

    private static void task8() {
        NavigableMap<Double, String> tariffs = new TreeMap<>();
        tariffs.put(99.0, "Start");
        tariffs.put(149.0, "Lite");
        tariffs.put(249.0, "Basic");
        tariffs.put(399.0, "Plus");
        tariffs.put(599.0, "Pro");
        tariffs.put(899.0, "Max");

        System.out.println("8. До 300: " + tariffs.headMap(300.0, false));
        System.out.println("   Від 399: " + tariffs.tailMap(399.0, true));

        NavigableMap<Double, String> desc = tariffs.descendingMap();
        desc.put(199.0, "Promo");
        System.out.println("   Оригінал після зміни через descendingMap: " + tariffs);
    }

    private static void task9() {
        EnumMap<OrderStatus, Integer> statusStats = new EnumMap<>(OrderStatus.class);
        for (OrderStatus st : OrderStatus.values()) {
            statusStats.put(st, 0);
        }

        OrderStatus[] orders = {
                OrderStatus.NEW, OrderStatus.PROCESSING, OrderStatus.SHIPPED,
                OrderStatus.DELIVERED, OrderStatus.DELIVERED, OrderStatus.CANCELLED,
                OrderStatus.NEW, OrderStatus.SHIPPED, OrderStatus.DELIVERED, OrderStatus.NEW
        };

        for (OrderStatus st : orders) {
            statusStats.put(st, statusStats.get(st) + 1);
        }
        System.out.println("9. Статуси замовлень (EnumMap): " + statusStats);
    }

    private static void task10() {
        EnumMap<DayOfWeek, ArrayList<String>> schedule = new EnumMap<>(DayOfWeek.class);
        schedule.computeIfAbsent(DayOfWeek.WEDNESDAY, d -> new ArrayList<>()).add("Алгоритми");
        schedule.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Java ООП");
        schedule.computeIfAbsent(DayOfWeek.FRIDAY, d -> new ArrayList<>()).add("Бази даних");
        System.out.println("10. Розклад за днями тижня: " + schedule);
    }

    private static void task11() {
        testNullSupport();
    }

    public static void testNullSupport() {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put(null, 1);
        hm.put("a", null);

        TreeMap<String, Integer> tm = new TreeMap<>();
        boolean tmNullKeyErr = false;
        try {
            tm.put(null, 1);
        } catch (NullPointerException e) {
            tmNullKeyErr = true;
        }
        tm.put("a", null);

        EnumMap<OrderStatus, Integer> em = new EnumMap<>(OrderStatus.class);
        boolean emNullKeyErr = false;
        try {
            em.put(null, 1);
        } catch (NullPointerException e) {
            emNullKeyErr = true;
        }
        em.put(OrderStatus.NEW, null);

        ConcurrentHashMap<String, Integer> chm = new ConcurrentHashMap<>();
        boolean chmNullErr = false;
        try {
            chm.put(null, 1);
        } catch (NullPointerException e) {
            chmNullErr = true;
        }

        System.out.println("11. HashMap OK=" + hm.size() + ", TreeMap null-key NPE=" + tmNullKeyErr + ", EnumMap null-key NPE=" + emNullKeyErr + ", ConcurrentHashMap null NPE=" + chmNullErr);
    }

    private static void task12() {
        ConcurrentHashMap<String, Integer> wordFreq = new ConcurrentHashMap<>();
        wordFreq.putIfAbsent("kotlin", 1);
        wordFreq.putIfAbsent("kotlin", 99);

        String[] tags = {"java", "map", "generics", "java", "big-o", "map", "java"};
        for (String w : tags) {
            wordFreq.merge(w, 1, Integer::sum);
        }
        wordFreq.compute("java", (k, v) -> v == null ? 0 : v * 10);
        System.out.println("12. ConcurrentHashMap частоти: " + wordFreq);
    }

    private static void task13() {
        Properties props = new Properties();
        props.setProperty("db.host", "localhost");
        props.setProperty("db.port", "5432");
        props.setProperty("app.mode", "dev");
        System.out.println("13. Properties db.host=" + props.getProperty("db.host", "127.0.0.1") + ", missing=" + props.getProperty("db.ssl", "false"));

        HashMap<String, Integer> normal = new HashMap<>();
        IdentityHashMap<String, Integer> identity = new IdentityHashMap<>();
        String s1 = new String("KEY");
        String s2 = new String("KEY");
        normal.put(s1, 1);
        normal.put(s2, 2);
        identity.put(s1, 1);
        identity.put(s2, 2);

        WeakHashMap<Object, String> weak = new WeakHashMap<>();
        Object tempKey = new String("temp");
        weak.put(tempKey, "value");
        System.out.println("    HashMap size=" + normal.size() + ", IdentityHashMap size=" + identity.size() + ", WeakHashMap size=" + weak.size());
    }

    private static void task14() {
        Hashtable<String, Integer> table = new Hashtable<>();
        ConcurrentHashMap<String, Integer> conc = new ConcurrentHashMap<>();

        boolean tableRejectedNull = false;
        try {
            table.put(null, 1);
        } catch (NullPointerException e) {
            tableRejectedNull = true;
        }

        boolean concRejectedNull = false;
        try {
            conc.put("k", null);
        } catch (NullPointerException e) {
            concRejectedNull = true;
        }

        int iterations = 100_000;
        long t1Start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            table.put("k" + (i % 1000), i);
            table.get("k" + (i % 1000));
        }
        long t1Ms = (System.nanoTime() - t1Start) / 1_000_000L;

        long t2Start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            conc.put("k" + (i % 1000), i);
            conc.get("k" + (i % 1000));
        }
        long t2Ms = (System.nanoTime() - t2Start) / 1_000_000L;

        System.out.println("14. Hashtable null-NPE=" + tableRejectedNull + " (" + t1Ms + " ms), ConcurrentHashMap null-NPE=" + concRejectedNull + " (" + t2Ms + " ms)");
    }

    private static void task15() throws InterruptedException {
        ConcurrentHashMap<String, Integer> endpointHits = new ConcurrentHashMap<>();
        Thread[] threads = new Thread[4];

        for (int t = 0; t < threads.length; t++) {
            threads[t] = new Thread(() -> {
                for (int i = 0; i < 10_000; i++) {
                    endpointHits.merge("/api/orders", 1, Integer::sum);
                }
            });
            threads[t].start();
        }

        for (Thread th : threads) {
            th.join();
        }
        System.out.println("15. Хіти /api/orders після 4 потоків: " + endpointHits.get("/api/orders"));
    }

    private static void task16() {
        HashMap<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("A1");
        map.put(key, "Запис A1");
        key.setCode("B2");
        System.out.println("16. Пошук після зміни ключа: " + map.get(key) + ", ключі: " + map.keySet());
    }

    private static void task17() {
        Repository<Integer, String> students = new Repository<>();
        students.save(1, "Олена");
        students.save(2, "Марк");
        Map<Integer, String> snap = students.findAllSnapshot();
        snap.clear();
        students.deleteById(2);

        Repository<String, Double> rates = new Repository<>();
        rates.save("USD", 41.5);
        System.out.println("17. Студенти: " + students.findAllSnapshot() + ", USD: " + rates.findById("USD"));
    }

    private static void task18() {
        Map<String, String> groupsByStudent = new LinkedHashMap<>();
        groupsByStudent.put("Анна", "ІПЗ-11");
        groupsByStudent.put("Богдан", "ІПЗ-12");
        groupsByStudent.put("Віра", "ІПЗ-11");
        groupsByStudent.put("Денис", "ІПЗ-12");

        System.out.println("18. Інвертована мапа: " + invertMap(groupsByStudent));
    }

    private static void task19() {
        Map<String, Integer> unsorted = new HashMap<>();
        unsorted.put("zebra", 3);
        unsorted.put("alpha", 1);
        unsorted.put("mango", 2);

        System.out.println("19. Відсортовано: " + sortByKey(unsorted) + ", maxKey: " + findMaxKey(unsorted));
    }

    private static void task20() {
        Map<String, Integer> unitsSold = new HashMap<>();
        unitsSold.put("Клавіатура", 14);
        unitsSold.put("Монітор", 6);
        unitsSold.put("Мишка", 25);

        System.out.println("20. Сума штук: " + sumValues(unitsSold) + ", лідер: " + findKeyWithMaxValue(unitsSold));
    }

    private static void task21() {
        FrequencyCounter<String> words = new FrequencyCounter<>();
        for (String w : List.of("java", "map", "java", "generics", "java", "map")) {
            words.record(w);
        }
        TreeMap<String, Integer> sortedFreq = FrequencyCounter.toSortedMap(words);
        System.out.println("21. Найчастіше слово: " + words.getMostFrequent() + " (" + words.getCount(words.getMostFrequent()) + "), TreeMap: " + sortedFreq);
    }

    private static void task22() {
        Map<String, Integer> intMap = new LinkedHashMap<>();
        intMap.put("a", 10);
        intMap.put("b", 20);
        printNumericMap(intMap);

        Map<Object, Number> target = new LinkedHashMap<>();
        copyEntries(intMap, target);
        System.out.println("22. Скопійовано через PECS: " + target);
    }

    private static void task23() {
        Map<String, Integer> m1 = Map.of("x", 10, "y", 5);
        Map<String, Integer> m2 = Map.of("y", 15, "z", 8);
        Map<String, Integer> merged = mergeMaps(m1, m2, Integer::sum);
        System.out.println("23. Злиття з сумою: " + merged);
    }

    private static void task24() {
        Map<String, Double> prices = new LinkedHashMap<>();
        prices.put("Книга", 320.0);
        prices.put("Навушники", 1450.0);
        prices.put("Чохол", 190.0);
        prices.put("SSD", 2100.0);

        Map<String, Double> expensive = new LinkedHashMap<>();
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            if (entry.getValue() > 500.0) {
                expensive.put(entry.getKey(), entry.getValue());
            }
        }
        System.out.println("24. Дорожчі за 500: " + expensive + ", оригінал без змін: " + prices.size());
    }

    private static void task25() {
        int n = 5_000;
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = i;
        }
        int target = (n - 2) + (n - 1);

        int[] naiveOps = new int[1];
        int[] fastOps = new int[1];
        int[] resNaive = twoSumNaive(nums, target, naiveOps);
        int[] resFast = twoSumFast(nums, target, fastOps);
        System.out.println("25. TwoSum O(n^2) індекси=" + resNaive[0] + "," + resNaive[1] + " (операцій=" + naiveOps[0] + ") vs O(n) індекси=" + resFast[0] + "," + resFast[1] + " (операцій=" + fastOps[0] + ")");
    }

    private static void task26() {
        int size = 50_000;
        ArrayList<Integer> list = new ArrayList<>(size);
        HashMap<Integer, Boolean> map = new HashMap<>(size);
        for (int i = 0; i < size; i++) {
            list.add(i);
            map.put(i, Boolean.TRUE);
        }

        long tListStart = System.nanoTime();
        int foundList = 0;
        for (int q = 0; q < 10_000; q++) {
            int needle = 25_000 + (q % 30_000);
            if (list.contains(needle)) {
                foundList++;
            }
        }
        double listMs = (System.nanoTime() - tListStart) / 1_000_000.0;

        long tMapStart = System.nanoTime();
        int foundMap = 0;
        for (int q = 0; q < 10_000; q++) {
            int needle = 25_000 + (q % 30_000);
            if (map.containsKey(needle)) {
                foundMap++;
            }
        }
        double mapMs = (System.nanoTime() - tMapStart) / 1_000_000.0;

        System.out.println("26. ArrayList.contains O(n)=" + listMs + " ms (знайдено=" + foundList + ") vs HashMap.containsKey O(1)=" + mapMs + " ms (знайдено=" + foundMap + ")");
    }

    private static void task27() {
        int n = 20_000;
        int[] a = new int[n];
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = i * 2;
            b[i] = i * 3;
        }

        long tFastStart = System.nanoTime();
        HashSet<Integer> setA = new HashSet<>();
        for (int x : a) {
            setA.add(x);
        }
        int matchesFast = 0;
        for (int y : b) {
            if (setA.contains(y)) {
                matchesFast++;
            }
        }
        double fastMs = (System.nanoTime() - tFastStart) / 1_000_000.0;

        long tNaiveStart = System.nanoTime();
        int matchesNaive = 0;
        for (int i = 0; i < 2_000; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i] == b[j]) {
                    matchesNaive++;
                }
            }
        }
        double naivePartialMs = (System.nanoTime() - tNaiveStart) / 1_000_000.0;
        System.out.println("27. Перетин O(n+m): знайдено=" + matchesFast + " за " + fastMs + " ms (наївний зріз 2000x20000: " + matchesNaive + " за " + naivePartialMs + " ms)");
    }

    private static void task28() {
        int n = 100_000;
        HashMap<Integer, Integer> hm = new HashMap<>();
        TreeMap<Integer, Integer> tm = new TreeMap<>();

        long tHmStart = System.nanoTime();
        for (int i = 0; i < n; i++) {
            hm.put(i, i * 2);
        }
        long sumHm = 0;
        for (int i = 0; i < n; i++) {
            sumHm = sumHm + hm.get(i);
        }
        double hmMs = (System.nanoTime() - tHmStart) / 1_000_000.0;

        long tTmStart = System.nanoTime();
        for (int i = 0; i < n; i++) {
            tm.put(i, i * 2);
        }
        long sumTm = 0;
        for (int i = 0; i < n; i++) {
            sumTm = sumTm + tm.get(i);
        }
        double tmMs = (System.nanoTime() - tTmStart) / 1_000_000.0;

        System.out.println("28. 100k put+get: HashMap O(1)=" + hmMs + " ms (sum=" + sumHm + ") vs TreeMap O(log n)=" + tmMs + " ms (sum=" + sumTm + ")");
    }

    private static void task29() {
        boolean r1 = areAnagrams("listen", "silent");
        boolean r2 = areAnagrams("літо", "тіло");
        boolean r3 = areAnagrams("java", "kotlin");
        System.out.println("29. Анаграми O(n): listen/silent=" + r1 + ", літо/тіло=" + r2 + ", java/kotlin=" + r3);
    }

    private static void task30() {
        int n = 35;
        long[] naiveCalls = new long[1];
        long t1 = System.nanoTime();
        long f1 = fibNaive(n, naiveCalls);
        double ms1 = (System.nanoTime() - t1) / 1_000_000.0;

        long[] memoCalls = new long[1];
        Map<Integer, Long> cache = new HashMap<>();
        long t2 = System.nanoTime();
        long f2 = fibMemo(n, cache, memoCalls);
        double ms2 = (System.nanoTime() - t2) / 1_000_000.0;

        System.out.println("30. Fib(" + n + ")=" + f1 + " | Naive O(2^n): викликів=" + naiveCalls[0] + " (" + ms1 + " ms) vs Memo O(n): викликів=" + memoCalls[0] + " (" + ms2 + " ms), збіг=" + (f1 == f2));
    }

    private static void task31() {
        System.out.println("31. Перший унікальний символ: abacabad -> " + findFirstUniqueChar("abacabad") + ", swiss -> " + findFirstUniqueChar("swiss"));
    }

    private static void task32() {
        int size = 50_000;
        HashMap<Integer, String> map = new HashMap<>(size);
        for (int i = 0; i < size; i++) {
            map.put(i, "VAL-" + i);
        }

        long tKey = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            map.containsKey(size - 1 - i);
        }
        double keyMs = (System.nanoTime() - tKey) / 1_000_000.0;

        long tVal = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            map.containsValue("VAL-" + (size - 1 - i));
        }
        double valMs = (System.nanoTime() - tVal) / 1_000_000.0;

        int[] sorted = new int[1_000_000];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = i * 2;
        }
        int target = 1_999_998;
        int linearSteps = 0;
        for (int i = 0; i < sorted.length; i++) {
            linearSteps++;
            if (sorted[i] == target) {
                break;
            }
        }

        int binSteps = 0;
        int lo = 0;
        int hi = sorted.length - 1;
        while (lo <= hi) {
            binSteps++;
            int mid = lo + (hi - lo) / 2;
            if (sorted[mid] == target) {
                break;
            } else if (sorted[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        System.out.println("32. containsKey O(1)=" + keyMs + " ms vs containsValue O(n)=" + valMs + " ms | 1M пошук: лінійний=" + linearSteps + " кроків vs бінарний O(log n)=" + binSteps + " кроків");
    }

    private static void task33() {
        Map<Integer, String> docs = new LinkedHashMap<>();
        docs.put(1, "Java collections and HashMap");
        docs.put(2, "TreeMap and sorted keys in Java");
        docs.put(3, "ConcurrentHashMap for threads");
        docs.put(4, "Big-O complexity and HashMap search");

        HashMap<String, TreeMap<Integer, Boolean>> index = new HashMap<>();
        for (Map.Entry<Integer, String> entry : docs.entrySet()) {
            int docId = entry.getKey();
            String[] words = entry.getValue().toLowerCase().split("[^a-zA-Z0-9-]+");
            for (String w : words) {
                if (!w.isEmpty()) {
                    index.computeIfAbsent(w, k -> new TreeMap<>()).put(docId, Boolean.TRUE);
                }
            }
        }

        TreeMap<Integer, Boolean> hmDocs = index.get("hashmap");
        System.out.println("33. Зворотний індекс 'hashmap': " + (hmDocs != null ? hmDocs.keySet() : "[]"));
    }

    private static void task34() {
        SimpleLruCache<String, Integer> cache = new SimpleLruCache<>(3);
        cache.put("A", 1);
        cache.put("B", 2);
        cache.put("C", 3);

        String[] queries = {"A", "D", "B", "A", "E", "C"};
        for (String q : queries) {
            Integer v = cache.fetch(q);
            if (v == null) {
                cache.put(q, q.charAt(0) - 'A' + 10);
            }
        }
        System.out.println("34. LRU HitRate=" + cache.getHitRate() + "%, кеш=" + cache);
    }

    private static void task35() {
        EnumMap<Department, TreeMap<String, Double>> deptSalaries = new EnumMap<>(Department.class);
        for (Department d : Department.values()) {
            deptSalaries.put(d, new TreeMap<>());
        }

        deptSalaries.get(Department.ENGINEERING).put("Коваленко", 3500.0);
        deptSalaries.get(Department.ENGINEERING).put("Бондар", 3200.0);
        deptSalaries.get(Department.DESIGN).put("Мельник", 2400.0);
        deptSalaries.get(Department.MARKETING).put("Шевченко", 2100.0);

        double companyTotal = 0.0;
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Department, TreeMap<String, Double>> entry : deptSalaries.entrySet()) {
            double deptSum = 0.0;
            for (double sal : entry.getValue().values()) {
                deptSum = deptSum + sal;
            }
            companyTotal = companyTotal + deptSum;
            sb.append(entry.getKey()).append("=").append(deptSum).append(" ").append(entry.getValue()).append("; ");
        }
        System.out.println("35. Фонд по відділах: " + sb + "| Разом: " + companyTotal);
    }

    private static void task36() {
        LinkedHashMap<String, Integer> activeSessions = new LinkedHashMap<>();
        activeSessions.put("tok_1", 5);
        activeSessions.put("tok_2", 45);
        activeSessions.put("tok_3", 12);
        activeSessions.put("tok_4", 90);
        activeSessions.put("tok_5", 30);
        activeSessions.put("tok_6", 65);

        try {
            for (String k : activeSessions.keySet()) {
                if (activeSessions.get(k) > 30) {
                    activeSessions.remove(k);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("36. Зловили ConcurrentModificationException при видаленні в for-each");
        }

        Iterator it = activeSessions.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = (Map.Entry<String, Integer>) it.next();
            if (entry.getValue() > 30) {
                it.remove();
            }
        }
        System.out.println("    Активні сесії (<=30 хв): " + activeSessions);
    }

    private static void task37() {
        HashMap<String, Double> productPrices = new HashMap<>();
        TreeMap<Double, ArrayList<String>> priceIndex = new TreeMap<>();

        String[] skus = {"SKU-1", "SKU-2", "SKU-3", "SKU-4", "SKU-5", "SKU-6"};
        double[] prices = {299.0, 750.0, 1200.0, 750.0, 2400.0, 1490.0};

        for (int i = 0; i < skus.length; i++) {
            productPrices.put(skus[i], prices[i]);
            priceIndex.computeIfAbsent(prices[i], p -> new ArrayList<>()).add(skus[i]);
        }

        Map<Double, ArrayList<String>> range = priceIndex.subMap(500.0, true, 1500.0, true);
        System.out.println("37. SKU-3 ціна=" + productPrices.get("SKU-3") + ", діапазон 500..1500: " + range);
    }

    private static void task38() {
        List<String> words = List.of("eat", "tea", "tan", "ate", "nat", "bat", "tab");
        System.out.println("38. Групи анаграм: " + groupAnagrams(words).values());
    }

    private static void task39() {
        ConfigHub hub = new ConfigHub();
        hub.setConfig(Environment.DEV, "db.url", "jdbc:h2:mem:dev");
        hub.setConfig(Environment.STAGE, "db.url", "jdbc:postgresql://stage-db:5432/app");
        hub.setConfig(Environment.PROD, "db.url", "jdbc:postgresql://prod-db:5432/app");

        Properties prodProps = hub.exportAsProperties(Environment.PROD);
        System.out.println("39. DEV=" + hub.getConfig(Environment.DEV, "db.url", "none") + ", PROD props=" + prodProps);
    }

    private static void task40() {
        System.out.println("40. Усі 40 завдань виконано! Готово до збірки та завантаження в Homework 14.");
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== ПРАКТИЧНА РОБОТА №14 ===");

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
        task31();
        task32();

        task33();
        task34();
        task35();
        task36();
        task37();
        task38();
        task39();
        task40();
    }
}