package semester1.practice11.homework.Practice_11;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.Vector;

public class Practice_11 {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИЧНА РОБОТА №11: ARRAYLIST, ОБГОРТКИ ТА ІТЕРАТОРИ ===\n");

        // --- БЛОК 1 (Завдання 1–8) ---
        demonstrateWrapperTwins();
        showCompilerUnderTheHood();
        List<Integer> parsed = parseNumbersFromStrings(new String[]{"120", "-45", "300", "abc", "1024", ""});
        System.out.println("3. Спарсені числа: " + parsed);
        findMinAndMax(parsed);
        testIntegerPool();

        ArrayList<Integer> temps = new ArrayList<>();
        temps.add(18);
        temps.add(22);
        temps.add(null);
        temps.add(15);
        temps.add(null);
        temps.add(20);
        try {
            int crash = temps.get(2);
            System.out.println(crash);
        } catch (NullPointerException e) {
            System.out.println("6. Перехоплено NPE при unboxing null: null.intValue()");
        }
        System.out.println("6. Сума без null: " + sumIgnoringNulls(temps));

        System.out.println("7. Цифри з рядка: " + extractDigitsFromText("Server-04: CPU 85%, RAM 16GB"));
        convertNumberSystems(42);

        // --- БЛОК 2 (Завдання 9–16) ---
        demonstrateArrayVsArrayList();
        System.out.println("10. Історія ємності (1..30): " + traceArrayListCapacity(30));

        Object[] oldArr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Object[] grownArr = growArrayManually(oldArr);
        grownArr[10] = 11;
        System.out.println("11. Новий масив після System.arraycopy (довжина 15): " + Arrays.toString(grownArr));

        ArrayList<String> pipeline = new ArrayList<>();
        pipeline.add("Compile");
        pipeline.add("Package");
        pipeline.add("Deploy");
        pipeline.add(0, "Checkout Git");
        pipeline.add(2, "Run Unit Tests");
        System.out.println("12. Pipeline (size=" + pipeline.size() + "): " + pipeline);

        ArrayList<Integer> speeds = new ArrayList<>(List.of(60, 85, 110, 95, 130));
        System.out.println("13. Перший=" + speeds.get(0) + ", центр=" + speeds.get(speeds.size() / 2)
                + ", останній=" + speeds.get(speeds.size() - 1));
        for (int i = 0; i < speeds.size(); i++) {
            if (speeds.get(i) > 100) {
                int oldSpeed = speeds.set(i, 100);
                System.out.println("   Обмежено швидкість з " + oldSpeed + " до 100 на індексі " + i);
            }
        }

        SimpleArrayList simple = new SimpleArrayList();
        for (int i = 1; i <= 12; i++) {
            simple.add("Item-" + i);
        }
        System.out.println("14. SimpleArrayList: size=" + simple.size() + ", capacity=" + simple.getCapacity());

        ArrayList<String> logs = new ArrayList<>(500);
        logs.add("Start");
        logs.ensureCapacity(1000);
        logs.trimToSize();
        System.out.println("15. Logs size після trimToSize: " + logs.size());

        ArrayList<Integer> scores = new ArrayList<>(List.of(45, 88, 92, 59, 74, 100, 38, 65));
        ArrayList<Integer> passed = extractPassedScores(scores, 60);
        System.out.println("16. Зараховані бали (" + passed.size() + " з " + scores.size() + "): " + passed);

        // --- БЛОК 3 (Завдання 17–24) ---
        ArrayList<Integer> nums = new ArrayList<>(List.of(10, 20, 30, 1, 40, 2));
        nums.remove(1); // видаляє за індексом 1 (число 20)
        nums.remove(Integer.valueOf(1)); // видаляє за значенням 1
        nums.remove(Integer.valueOf(2)); // видаляє за значенням 2
        System.out.println("17. Після remove(index) та remove(Integer.valueOf): " + nums);

        ArrayList<String> langs = new ArrayList<>(List.of("Java", "Python", "C++", "Java", "Kotlin", "Java"));
        System.out.println("18. contains Kotlin=" + langs.contains("Kotlin") + ", first Java=" + langs.indexOf("Java")
                + ", last Java=" + langs.lastIndexOf("Java") + ", count Java=" + countOccurrences(langs, "Java"));

        ArrayList<String> cart = new ArrayList<>();
        System.out.println("19. Порожній кошик isEmpty=" + cart.isEmpty() + ", size=" + cart.size());
        cart.addAll(List.of("Книга", "Мишка", "Кабель", "Килимок"));
        System.out.println("   Після додавання isEmpty=" + cart.isEmpty() + ", size=" + cart.size());
        cart.clear();
        System.out.println("   Після clear() isEmpty=" + cart.isEmpty() + ", size=" + cart.size());

        ArrayList<String> cities = new ArrayList<>(List.of("Київ", "Львів", "Одеса", "Харків", "Дніпро"));
        String[] cityArr = cities.toArray(new String[0]);
        ArrayList<String> backToCities = new ArrayList<>(Arrays.asList(cityArr));
        System.out.println("20. toArray=" + Arrays.toString(cityArr) + " -> назад=" + backToCities);

        manageTaskList();
        System.out.println("22. Без дублікатів: " + deduplicate(List.of(5, 12, 5, 8, 12, 20, 5)));

        List<String> javaPassed = new ArrayList<>(List.of("Іван", "Олена", "Максим", "Софія"));
        List<String> sqlPassed = new ArrayList<>(List.of("Олена", "Максим", "Тарас"));
        List<String> bothPassed = new ArrayList<>(javaPassed);
        bothPassed.retainAll(sqlPassed);
        List<String> onlyJava = new ArrayList<>(javaPassed);
        onlyJava.removeAll(sqlPassed);
        System.out.println("23. Обидва іспити: " + bothPassed + ", лише Java: " + onlyJava);

        ArrayList<String> statuses = new ArrayList<>(List.of("NEW", "PENDING", "NEW", "DONE", "NEW"));
        int replacedCount = replaceAllValues(statuses, "NEW", "IN_PROGRESS");
        System.out.println("24. Замінено " + replacedCount + " статусів: " + statuses);

        // --- БЛОК 4 (Завдання 25–32) ---
        demonstrateTypeInference();
        demonstrateVarDiamondDanger();
        exploreCollectionHierarchy();

        ArrayList<String> sampleList = new ArrayList<>(List.of("First", "Middle", "Last"));
        printElements(sampleList);
        printSummary(sampleList);
        System.out.println("28. Перший і останній елемент: " + getFirstAndLast(sampleList));

        demonstrateListBranchClasses();

        ArrayList<String> modules = new ArrayList<>(List.of("Core Java", "OOP", "Collections", "Streams", "Multithreading"));
        Iterator<String> modIt = modules.iterator();
        int totalChars = 0;
        System.out.print("30. Модулі через Iterator: ");
        while (modIt.hasNext()) {
            String m = modIt.next();
            totalChars += m.length();
            System.out.print(m + " ");
        }
        System.out.println("(всього символів: " + totalChars + ")");

        ArrayList<Integer> signedNums = new ArrayList<>(List.of(15, -3, 42, -10, 8, -1, 25));
        try {
            for (Integer x : signedNums) {
                if (x < 0) signedNums.remove(x);
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("31. Перехоплено ConcurrentModificationException при видаленні під час for-each!");
        }
        removeNegativesWithIterator(signedNums);
        System.out.println("31. Безпечно видалено від'ємні через Iterator.remove(): " + signedNums);

        demonstrateListIteratorFiltering();

        // --- БЛОК 5 (Завдання 33–40) ---
        List<Integer> mixed = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        ArrayList<Integer> evens = new ArrayList<>();
        ArrayList<Integer> odds = new ArrayList<>();
        splitEvenAndOdd(mixed, evens, odds);
        System.out.println("33. Парні=" + evens + ", Непарні=" + odds);

        ArrayList<Integer> rangeList = new ArrayList<>(List.of(5, 12, 18, 25, 30, 42, 50, 8, 15, 60));
        int removedInRange = removeInRange(rangeList, 10, 25);
        System.out.println("34. Видалено у [10..25]: " + removedInRange + ", залишок=" + rangeList);

        ArrayList<String> letters = new ArrayList<>(List.of("A", "B", "C", "D", "E"));
        reverseInPlace(letters);
        System.out.println("35. Розворот на місці: " + letters);

        String[] mergedArr = mergeUniqueToArray(List.of("API", "DB", "UI"), List.of("DB", "Cache", "API", "Auth"));
        System.out.println("36. Злиття без дублікатів у масив: " + Arrays.toString(mergedArr));

        ArrayList<Integer> rotList = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        rotateRight(rotList, 2);
        System.out.println("37. Зсув праворуч на 2: " + rotList);

        List<String> receipt = List.of("Хліб: 35", "Молоко: 48", "Помилка сканера: N/A", "Кава: 240", "Пакет: 5", "Сир: 185");
        System.out.println("38. Сума покупок >= 40 грн: " + processReceiptPrices(receipt));

        benchmarkArrayListVsLinkedList();

        System.out.println("\n40. Усі 40 завдань Практичної роботи №11 виконано! Готово до git commit та git push.");
    }

    // ==========================================
    // БЛОК 1: ОБГОРТКИ, AUTOBOXING, МЕТОДИ (1–8)
    // ==========================================

    public static void demonstrateWrapperTwins() {
        Byte bObj = Byte.valueOf((byte) 10);
        Short sObj = Short.valueOf((short) 300);
        Integer iObj = Integer.valueOf(42);
        Long lObj = Long.valueOf(100000L);
        Float fObj = Float.valueOf(3.14f);
        Double dObj = Double.valueOf(2.718);
        Character cObj = Character.valueOf('J');
        Boolean boolObj = Boolean.valueOf(true);

        // Колекції працюють лише з посилальними типами (ArrayList<int> не компілюється)
        ArrayList<Integer> wrapperList = new ArrayList<>();
        wrapperList.add(iObj);
        System.out.println("1. Класи-близнюки: " + bObj + ", " + sObj + ", " + wrapperList.get(0)
                + ", " + lObj + ", " + fObj + ", " + dObj + ", " + cObj + ", " + boolObj);
    }

    public static void showCompilerUnderTheHood() {
        // Неявний Autoboxing / Unboxing
        int raw = 42;
        Integer boxedImplicit = raw;
        int unboxedImplicit = boxedImplicit;

        // Явний код, який генерує компілятор javac під капотом
        Integer boxedExplicit = Integer.valueOf(raw);
        int unboxedExplicit = boxedExplicit.intValue();
        Double dExplicit = Double.valueOf(3.14);
        boolean bExplicit = Boolean.valueOf(true).booleanValue();

        System.out.println("2. Під капотом компілятора: implicit=" + unboxedImplicit
                + ", explicit=" + unboxedExplicit + ", d=" + dExplicit.doubleValue() + ", b=" + bExplicit);
    }

    public static List<Integer> parseNumbersFromStrings(String[] inputs) {
        ArrayList<Integer> result = new ArrayList<>();
        int sum = 0;
        for (String item : inputs) {
            try {
                int primitiveVal = Integer.parseInt(item);
                Integer boxedVal = Integer.valueOf(item);
                sum += primitiveVal;
                result.add(boxedVal);
            } catch (NumberFormatException e) {
                System.out.println("   Пропущено некоректне число: '" + item + "'");
            }
        }
        System.out.println("   Сума коректних чисел (через parseInt): " + sum);
        return result;
    }

    public static void findMinAndMax(List<Integer> numbers) {
        System.out.println("4. Константи: Integer.MAX_VALUE=" + Integer.MAX_VALUE
                + ", Integer.MIN_VALUE=" + Integer.MIN_VALUE);
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (Integer n : numbers) {
            if (n != null) {
                if (n < min) min = n;
                if (n > max) max = n;
            }
        }
        boolean overflowHappened = (Integer.MAX_VALUE + 1) == Integer.MIN_VALUE;
        System.out.println("   min=" + min + ", max=" + max + ", переповнення MAX_VALUE+1==MIN_VALUE: " + overflowHappened);
    }

    public static void testIntegerPool() {
        Integer a = 100;
        Integer b = 100;
        Integer x = 250;
        Integer y = 250;
        System.out.println("5. IntegerCache [-128..127]: (100==100)=" + (a == b)
                + ", поза кешем (250==250)=" + (x == y) + ", але 250.equals(250)=" + x.equals(y));
    }

    public static int sumIgnoringNulls(List<Integer> list) {
        int sum = 0;
        for (Integer val : list) {
            if (val != null) {
                sum += val;
            }
        }
        return sum;
    }

    public static List<Integer> extractDigitsFromText(String text) {
        ArrayList<Integer> digits = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isDigit(ch)) {
                digits.add(Integer.valueOf(String.valueOf(ch)));
            }
        }
        double temp = Double.parseDouble("36.6");
        if (!Double.isNaN(temp) && !Double.isInfinite(temp)) {
            System.out.println("7. Коректне double значення: " + Double.valueOf(temp));
        }
        return digits;
    }

    public static void convertNumberSystems(int number) {
        System.out.println("8. Число " + number + ": bin=" + Integer.toBinaryString(number)
                + ", oct=" + Integer.toOctalString(number) + ", hex=" + Integer.toHexString(number)
                + " | parse '101010'(2)=" + Integer.parseInt("101010", 2)
                + ", parse 'FF'(16)=" + Integer.parseInt("FF", 16));
    }

    // ==========================================
    // БЛОК 2: ARRAYLIST ТА ВНУТРІШНЯ БУДОВА (9–16)
    // ==========================================

    public static void demonstrateArrayVsArrayList() {
        String[] fixedArray = new String[3];
        fixedArray[0] = "Київ";
        fixedArray[1] = "Львів";
        fixedArray[2] = "Одеса";
        try {
            fixedArray[3] = "Харків";
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("9. Звичайний масив має фіксовану довжину 3 і не вміщує 4-й елемент.");
        }

        ArrayList<String> dynamicList = new ArrayList<>(Arrays.asList(fixedArray));
        dynamicList.add("Харків");
        dynamicList.add(1, "Дніпро");
        dynamicList.remove(0);
        System.out.println("9. Динамічний ArrayList: " + dynamicList);
    }

    public static List<Integer> traceArrayListCapacity(int elementsCount) {
        ArrayList<Integer> capacitiesLog = new ArrayList<>();
        int capacity = 0;
        for (int size = 1; size <= elementsCount; size++) {
            if (capacity == 0) {
                capacity = 10;
                capacitiesLog.add(capacity);
            } else if (size > capacity) {
                capacity = capacity + (capacity >> 1);
                capacitiesLog.add(capacity);
            }
        }
        return capacitiesLog;
    }

    public static Object[] growArrayManually(Object[] oldData) {
        int newCapacity = oldData.length + (oldData.length >> 1);
        Object[] newData = new Object[newCapacity];
        System.arraycopy(oldData, 0, newData, 0, oldData.length);
        return newData;
    }

    static class SimpleArrayList {
        private Object[] data = new Object[10];
        private int size = 0;

        public void add(Object element) {
            if (size == data.length) {
                int newCap = data.length + (data.length >> 1);
                Object[] next = new Object[newCap];
                System.arraycopy(data, 0, next, 0, size);
                data = next;
            }
            data[size++] = element;
        }

        public Object get(int index) {
            return data[index];
        }

        public int size() {
            return size;
        }

        public int getCapacity() {
            return data.length;
        }
    }

    public static ArrayList<Integer> extractPassedScores(List<Integer> allScores, int minPassScore) {
        ArrayList<Integer> passed = new ArrayList<>();
        for (int i = 0; i < allScores.size(); i++) {
            int score = allScores.get(i);
            if (score >= minPassScore) {
                passed.add(score);
            }
        }
        return passed;
    }

    // ==========================================
    // БЛОК 3: ОСНОВНІ МЕТОДИ ARRAYLIST (17–24)
    // ==========================================

    public static int countOccurrences(List<String> list, String target) {
        int count = 0;
        for (String item : list) {
            if (Objects.equals(item, target)) count++;
        }
        return count;
    }

    public static void manageTaskList() {
        ArrayList<String> tasks = new ArrayList<>();
        if (tasks.isEmpty()) {
            tasks.add("Створити репозиторій");
            tasks.add("Написати класи");
            tasks.add("Протестувати методи");
            tasks.add("Зробити коміт");
            tasks.add("Відправити на GitHub");
            tasks.add(0, "Прочитати умову задачі");
        }
        String firstTask = tasks.get(0);
        tasks.set(0, firstTask + " [DONE]");
        boolean hasCommit = tasks.contains("Зробити коміт");
        tasks.remove("Написати класи");
        tasks.remove(1);
        Object[] exported = tasks.toArray();
        System.out.println("21. Задачі (size=" + tasks.size() + ", hasCommit=" + hasCommit
                + ", arrayLen=" + exported.length + "): " + tasks);
        tasks.clear();
    }

    public static <T> ArrayList<T> deduplicate(List<T> source) {
        ArrayList<T> unique = new ArrayList<>();
        for (T item : source) {
            if (!unique.contains(item)) {
                unique.add(item);
            }
        }
        return unique;
    }

    public static int replaceAllValues(List<String> list, String oldValue, String newValue) {
        int changes = 0;
        for (int i = 0; i < list.size(); i++) {
            if (Objects.equals(list.get(i), oldValue)) {
                list.set(i, newValue);
                changes++;
            }
        }
        return changes;
    }

    // ==========================================
    // БЛОК 4: VAR, <>, ІЄРАРХІЯ, ITERATOR (25–32)
    // ==========================================

    public static void demonstrateTypeInference() {
        List<Integer> list1 = new ArrayList<>();
        var list2 = new ArrayList<Integer>();
        var names = new ArrayList<String>(List.of("Анна", "Богдан"));
        list1.add(10);
        list2.add(20);
        System.out.println("25. Виведення типів: list1=" + list1 + ", list2=" + list2 + ", names=" + names);
    }

    public static void demonstrateVarDiamondDanger() {
        var unsafeList = new ArrayList<>();
        unsafeList.add(42);
        unsafeList.add("Java");
        unsafeList.add(true);
        try {
            Integer wrongCast = (Integer) unsafeList.get(1);
            System.out.println(wrongCast);
        } catch (ClassCastException e) {
            System.out.println("26. Пастка var + <>: виведено ArrayList<Object>, каст рядка до Integer дав ClassCastException.");
        }
        var safeList = new ArrayList<Integer>();
        safeList.add(77);
        System.out.println("   Безпечний запис var safeList = new ArrayList<Integer>(): " + safeList);
    }

    public static void exploreCollectionHierarchy() {
        List<String> al = new ArrayList<>();
        List<String> ll = new LinkedList<>();
        Vector<String> vec = new Vector<>();
        Stack<String> stk = new Stack<>();
        Set<String> set = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();

        boolean ok = (al instanceof Collection && al instanceof Iterable)
                && (set instanceof Collection && set instanceof Iterable)
                && (queue instanceof Collection && queue instanceof Iterable)
                && (vec instanceof List && stk instanceof List && ll instanceof List);
        System.out.println("27. Ієрархія Iterable -> Collection -> List/Set/Queue підтверджена: " + ok);
    }

    public static <E> void printElements(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        StringBuilder sb = new StringBuilder("28. Iterable обхід: [");
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) sb.append(", ");
        }
        sb.append("]");
        System.out.println(sb);
    }

    public static <E> void printSummary(Collection<E> collection) {
        System.out.println("   Collection summary: size=" + collection.size() + ", isEmpty=" + collection.isEmpty());
    }

    public static <E> List<E> getFirstAndLast(List<E> list) {
        return List.of(list.get(0), list.get(list.size() - 1));
    }

    public static void demonstrateListBranchClasses() {
        LinkedList<String> ll = new LinkedList<>();
        ll.addFirst("Head");
        ll.addLast("Tail");

        Vector<String> v = new Vector<>();
        v.addElement("V1");
        v.addElement("V2");

        Stack<String> stack = new Stack<>();
        stack.push("Книга 1");
        stack.push("Книга 2");
        stack.push("Книга 3");
        String top = stack.peek();
        String popped = stack.pop();
        System.out.println("29. List гілка: LinkedList=" + ll + ", Vector=" + v.elementAt(0)
                + ", Stack peek=" + top + ", popped=" + popped);
    }

    public static void removeNegativesWithIterator(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() < 0) {
                it.remove();
            }
        }
    }

    public static void demonstrateListIteratorFiltering() {
        ArrayList<String> logs = new ArrayList<>(List.of("INFO: Start", "DEBUG: Init", "ERROR: Timeout", "DEBUG: Retry", "INFO: Done"));
        Iterator<String> it = logs.iterator();
        while (it.hasNext()) {
            if (it.next().startsWith("DEBUG:")) {
                it.remove();
            }
        }
        ListIterator<String> listIt = logs.listIterator();
        while (listIt.hasNext()) {
            String entry = listIt.next();
            if (entry.startsWith("ERROR:")) {
                listIt.set("CRITICAL " + entry);
            }
        }
        StringBuilder back = new StringBuilder();
        while (listIt.hasPrevious()) {
            back.append(listIt.previous()).append(" | ");
        }
        System.out.println("32. Логи після фільтрації та оновлення: " + logs + " (зворотний обхід: " + back + ")");
    }

    // ==========================================
    // БЛОК 5: КОМПЛЕКСНІ ЗАДАЧІ ТА АЛГОРИТМИ (33–40)
    // ==========================================

    public static void splitEvenAndOdd(List<Integer> source, List<Integer> evens, List<Integer> odds) {
        Iterator<Integer> it = source.iterator();
        int maxEven = Integer.MIN_VALUE;
        int maxOdd = Integer.MIN_VALUE;
        while (it.hasNext()) {
            int n = it.next();
            if (n % 2 == 0) {
                evens.add(n);
                if (n > maxEven) maxEven = n;
            } else {
                odds.add(n);
                if (n > maxOdd) maxOdd = n;
            }
        }
        System.out.println("   maxEven=" + maxEven + ", maxOdd=" + maxOdd);
    }

    public static int removeInRange(List<Integer> list, int min, int max) {
        int removed = 0;
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int val = it.next();
            if (val >= min && val <= max) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static <T> void reverseInPlace(List<T> list) {
        int n = list.size();
        for (int i = 0; i < n / 2; i++) {
            T left = list.get(i);
            T right = list.get(n - 1 - i);
            list.set(i, right);
            list.set(n - 1 - i, left);
        }
    }

    public static String[] mergeUniqueToArray(List<String> first, List<String> second) {
        var merged = new ArrayList<String>();
        for (String s : first) {
            if (!merged.contains(s)) merged.add(s);
        }
        for (String s : second) {
            if (!merged.contains(s)) merged.add(s);
        }
        return merged.toArray(new String[0]);
    }

    public static <T> void rotateRight(List<T> list, int k) {
        if (list.isEmpty() || k <= 0) return;
        int steps = k % list.size();
        for (int i = 0; i < steps; i++) {
            T last = list.remove(list.size() - 1);
            list.add(0, last);
        }
    }

    public static int processReceiptPrices(List<String> receiptLines) {
        var prices = new ArrayList<Integer>();
        for (String line : receiptLines) {
            int colonIdx = line.indexOf(':');
            if (colonIdx != -1) {
                String rawPrice = line.substring(colonIdx + 1).trim();
                try {
                    prices.add(Integer.parseInt(rawPrice));
                } catch (NumberFormatException ignored) {
                }
            }
        }
        Iterator<Integer> it = prices.iterator();
        while (it.hasNext()) {
            if (it.next() < 40) {
                it.remove();
            }
        }
        int total = 0;
        for (int p : prices) total += p;
        return total;
    }

    public static void benchmarkArrayListVsLinkedList() {
        List<Integer> al = new ArrayList<>();
        List<Integer> ll = new LinkedList<>();

        long t1 = System.nanoTime();
        for (int i = 0; i < 20_000; i++) al.add(0, i);
        long alInsertNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        for (int i = 0; i < 20_000; i++) ll.add(0, i);
        long llInsertNs = System.nanoTime() - t2;

        long t3 = System.nanoTime();
        long sumAl = 0;
        for (int i = 0; i < 20_000; i++) sumAl += al.get(al.size() / 2);
        long alGetNs = System.nanoTime() - t3;

        long t4 = System.nanoTime();
        long sumLl = 0;
        for (int i = 0; i < 20_000; i++) sumLl += ll.get(ll.size() / 2);
        long llGetNs = System.nanoTime() - t4;

        System.out.printf(Locale.US, "39. Benchmark (20k): add(0) ArrayList=%.2fms vs LinkedList=%.2fms | get(mid) ArrayList=%.2fms vs LinkedList=%.2fms (sums=%d/%d)%n",
                alInsertNs / 1e6, llInsertNs / 1e6, alGetNs / 1e6, llGetNs / 1e6, sumAl, sumLl);
    }
}
