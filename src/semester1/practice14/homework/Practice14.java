package semester1.practice14.homework;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

enum TaskPriority {
    LOW, MEDIUM, HIGH, CRITICAL
}

public class Practice14 {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИЧНА РОБОТА №14 ===\n");

        System.out.println("--- Порівняння HashMap, LinkedHashMap та TreeMap ---");
        Map<String, Integer> hashMap = new HashMap<>();
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();

        String[] cities = {"Київ", "Львів", "Одеса", "Дніпро", "Харків", "Вінниця"};
        int[] pop = {2950, 720, 1010, 980, 1420, 370};

        for (int i = 0; i < cities.length; i++) {
            hashMap.put(cities[i], pop[i]);
            linkedHashMap.put(cities[i], pop[i]);
            treeMap.put(cities[i], pop[i]);
        }

        System.out.println("HashMap: " + hashMap);
        System.out.println("LinkedHashMap: " + linkedHashMap);
        System.out.println("TreeMap: " + treeMap);

        System.out.println("\n--- Обхід через keySet, values та entrySet ---");
        double totalPop = 0;
        for (int value : linkedHashMap.values()) {
            totalPop += value;
        }
        System.out.println("Сума значень у LinkedHashMap: " + totalPop);

        String maxCity = null;
        int maxPop = -1;
        for (Map.Entry<String, Integer> entry : treeMap.entrySet()) {
            if (entry.getValue() > maxPop) {
                maxPop = entry.getValue();
                maxCity = entry.getKey();
            }
        }
        System.out.println("Найбільше значення в TreeMap: " + maxCity + " -> " + maxPop);

        System.out.println("\n--- LinkedHashMap (accessOrder = true) та LRU-кеш ---");
        SimpleLruCache<String, String> cache = new SimpleLruCache<>(3);
        cache.put("home", "Головна");
        cache.put("catalog", "Каталог");
        cache.put("cart", "Кошик");
        cache.get("home");
        cache.put("profile", "Профіль");
        System.out.println("Стан кешу (ємність 3): " + cache);

        System.out.println("\n--- Навігація в TreeMap та зворотний порядок ---");
        NavigableMap<Integer, String> scoresDesc = new TreeMap<>(Collections.reverseOrder());
        scoresDesc.put(1450, "CyberWolf");
        scoresDesc.put(2100, "NovaStar");
        scoresDesc.put(1820, "ByteNinja");
        scoresDesc.put(2480, "PixelQueen");
        scoresDesc.put(1290, "ShadowFox");

        System.out.println("Рейтинг за спаданням: " + scoresDesc);
        System.out.println("Перший ключ: " + scoresDesc.firstKey() + ", останній: " + scoresDesc.lastKey());
        System.out.println("Діапазон [2200 .. 1500]: " + scoresDesc.subMap(2200, true, 1500, true));

        System.out.println("\n--- EnumMap, заборона null та Iterator.remove() ---");
        EnumMap<TaskPriority, ArrayList<String>> board = new EnumMap<>(TaskPriority.class);
        for (TaskPriority p : TaskPriority.values()) {
            board.put(p, new ArrayList<>());
        }
        board.get(TaskPriority.LOW).add("Оновити README");
        board.get(TaskPriority.LOW).add("Прибрати логи [DONE]");
        board.get(TaskPriority.HIGH).add("Фікс авторизації [DONE]");
        board.get(TaskPriority.CRITICAL).add("Перевірити бекап БД");

        try {
            board.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("EnumMap не приймає null-ключ (NullPointerException)");
        }

        int removedCount = removeDoneTasks(board);
        System.out.println("Видалено виконаних задач: " + removedCount);
        System.out.println("Дошка після очищення: " + board);

        System.out.println("\n--- ConcurrentHashMap ---");
        ConcurrentHashMap<String, Integer> wordCounts = new ConcurrentHashMap<>();
        String[] words = {"java", "map", "generics", "java", "big-o", "map", "java"};
        for (String w : words) {
            wordCounts.merge(w, 1, Integer::sum);
        }
        wordCounts.putIfAbsent("kotlin", 1);
        System.out.println("Частоти у ConcurrentHashMap: " + wordCounts);

        System.out.println("\n--- Generics та сховище ---");
        KeyValueStore<String, Double> prices = new KeyValueStore<>();
        prices.putItem("Кава", 65.0);
        prices.putItem("Чай", 45.0);
        prices.putItem("Обід", 180.0);
        System.out.println("Сума числових значень: " + sumNumbers(prices.getSnapshot()));

        System.out.println("\n--- Оцінка складності: O(n^2) vs O(n) ---");
        compareSearchComplexity();
    }

    public static int removeDoneTasks(EnumMap<TaskPriority, ArrayList<String>> board) {
        int removed = 0;
        for (Map.Entry<TaskPriority, ArrayList<String>> entry : board.entrySet()) {
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    it.remove();
                    removed++;
                }
            }
        }
        return removed;
    }

    public static <K, V extends Number> double sumNumbers(Map<K, V> map) {
        double sum = 0.0;
        for (V val : map.values()) {
            sum += val.doubleValue();
        }
        return sum;
    }

    public static void compareSearchComplexity() {
        int n = 20000;
        List<Integer> list = new ArrayList<>(n);
        Map<Integer, Integer> map = new HashMap<>(n * 2);

        for (int i = 0; i < n; i++) {
            list.add(i);
            map.put(i, i * 10);
        }

        int target = n - 1;

        long t1 = System.nanoTime();
        boolean foundInList = list.contains(target);
        long timeList = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        boolean foundInMap = map.containsKey(target);
        long timeMap = System.nanoTime() - t2;

        System.out.println("ArrayList.contains() O(n): " + foundInList + ", час: " + (timeList / 1_000_000.0) + " мс");
        System.out.println("HashMap.containsKey() O(1): " + foundInMap + ", час: " + (timeMap / 1_000_000.0) + " мс");
    }
}

class SimpleLruCache<K, V> extends LinkedHashMap<K, V> {
    private final int maxSize;

    public SimpleLruCache(int maxSize) {
        super(maxSize, 0.75f, true);
        this.maxSize = maxSize;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > maxSize;
    }
}

class KeyValueStore<K, V> {
    private final Map<K, V> data = new LinkedHashMap<>();

    public void putItem(K key, V value) {
        if (key != null && value != null) {
            data.put(key, value);
        }
    }

    public V getItem(K key) {
        return data.get(key);
    }

    public Map<K, V> getSnapshot() {
        return new LinkedHashMap<>(data);
    }
}