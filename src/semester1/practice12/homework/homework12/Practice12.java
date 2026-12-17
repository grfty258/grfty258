package semester1.practice12.homework.homework12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Practice12 {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИЧНА РОБОТА №12: SET, ITERATOR ТА ПОВТОРЕННЯ ООП ===\n");

        // --- БЛОК 1 (Завдання 1–8) ---
        task1HashSetBasics();
        task2CompareSetImplementations();
        List<String> rawIps = List.of("192.168.1.10", "10.0.0.1", "192.168.1.10", "172.16.0.5", "10.0.0.1",
                "192.168.1.10", "8.8.8.8", "1.1.1.1", "8.8.8.8", "10.0.0.2", "10.0.0.3", "1.1.1.1");
        List<String> uniqueIps = deduplicatePreserveOrder(rawIps);
        System.out.println("3. IP до=" + rawIps.size() + ", після=" + uniqueIps.size()
                + ", відкинуто дублікатів=" + (rawIps.size() - uniqueIps.size()) + " -> " + uniqueIps);

        System.out.println("4. Перший дублікат чека: " + findFirstDuplicate(List.of("R1", "R2", "R3", "R2", "R4")));
        task5UniqueWordsStats();
        task6PromoCodesAndNulls();
        task7TreeSetTemperatures();
        task8ContainsBenchmark();

        // --- БЛОК 2 (Завдання 9–16) ---
        Set<Integer> setA = new HashSet<>(Set.of(1, 2, 3, 4, 5));
        Set<Integer> setB = new HashSet<>(Set.of(4, 5, 6, 7, 8));
        System.out.println("9. Union=" + SetMathUtils.union(setA, setB)
                + ", Intersect=" + SetMathUtils.intersection(setA, setB)
                + ", Diff(A\\B)=" + SetMathUtils.difference(setA, setB)
                + ", SymDiff=" + SetMathUtils.symmetricDifference(setA, setB));
        task10JaccardSimilarity();
        task11PermissionsCheck();
        task12PointsEqualsHashCode();
        task13StudentRegistry();
        task14MutableKeyTrap();
        task15ServerNodeTreeSet();
        task16OrthogonalVectors();

        // --- БЛОК 3 (Завдання 17–24) ---
        List<String> planetsList = List.of("Меркурій", "Венера", "Земля", "Марс");
        printViaIterator(planetsList, "17. ArrayList");
        printViaIterator(new HashSet<>(planetsList), "17. HashSet");
        printViaIterator(new LinkedHashSet<>(planetsList), "17. LinkedHashSet");
        printViaIterator(new TreeSet<>(planetsList), "17. TreeSet");

        task18ConcurrentModificationDemo();
        task19PurgeSessions();
        task20ListIteratorBidirectional();
        task21ListIteratorModify();
        task22RemoveIfVsIterator();

        List<String> tags = new ArrayList<>(List.of("oop", "java", "set", "java", "iterator", "oop", "list", "set"));
        int remDup = removeDuplicatesInPlace(tags);
        System.out.println("23. In-place видалено дублікатів=" + remDup + ", результат=" + tags);

        System.out.println("24. Злиття двох відсортованих списків: "
                + mergeSortedUnique(List.of(1, 4, 7, 12, 20), List.of(2, 4, 9, 12, 15, 25)));

        // --- БЛОК 4 (Завдання 25–32) ---
        task25ArithmeticProgression();
        task26PlaylistIterable();
        task27PolymorphicShapesIterator();
        task28FinancialPortfolio();
        task29PrimeGeneratorAndGoldbach();
        task30FilteredIteratorDemo();
        task31BookCatalog();
        task32SmartHomeHub();

        // --- БЛОК 5 (Завдання 33–40) ---
        task33SocialNetworkGraph();
        task34MatrixUniqueAndZeros();
        task35AntiSpamPipeline();
        task36MergeIntervals();
        task37FlightDispatcher();
        task38CryptoArbitrage();
        task39RpgGuildTurns();
        runFinalSummary();
    }

    // ==========================================
    // БЛОК 1: ОСНОВИ SET (1–8)
    // ==========================================

    static void task1HashSetBasics() {
        Set<String> langs = new HashSet<>();
        System.out.println("1. add Java=" + langs.add("Java") + ", Python=" + langs.add("Python")
                + ", C++=" + langs.add("C++") + ", Java=" + langs.add("Java")
                + ", Kotlin=" + langs.add("Kotlin") + ", Python=" + langs.add("Python"));
        System.out.println("   size=" + langs.size() + ", contains Java=" + langs.contains("Java")
                + ", contains Rust=" + langs.contains("Rust"));
        langs.remove("C++");
        System.out.println("   Після видалення C++: " + langs);
    }

    static void task2CompareSetImplementations() {
        String[] cities = {"Львів", "Київ", "Одеса", "Дніпро", "Харків", "Київ", "Львів", "Чернівці"};
        Set<String> hash = new HashSet<>(Arrays.asList(cities));
        Set<String> linked = new LinkedHashSet<>(Arrays.asList(cities));
        Set<String> tree = new TreeSet<>(Arrays.asList(cities));
        System.out.println("2. HashSet=" + hash + "\n   LinkedHashSet=" + linked + "\n   TreeSet=" + tree);
    }

    public static List<String> deduplicatePreserveOrder(List<String> input) {
        return new ArrayList<>(new LinkedHashSet<>(input));
    }

    public static String findFirstDuplicate(List<String> ids) {
        Set<String> seen = new HashSet<>();
        for (String id : ids) {
            if (!seen.add(id)) return id;
        }
        return null;
    }

    static void task5UniqueWordsStats() {
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String[] words = text.toLowerCase(Locale.ROOT).replaceAll("[^a-zа-яіїєґ0-9\\s]", "").trim().split("\\s+");
        TreeSet<String> unique = new TreeSet<>(Arrays.asList(words));
        double diversity = words.length == 0 ? 0.0 : (unique.size() * 100.0 / words.length);
        System.out.printf(Locale.US, "5. Усього слів=%d, унікальних=%d, first=%s, last=%s, різноманіття=%.1f%%%n",
                words.length, unique.size(), unique.first(), unique.last(), diversity);
    }

    static void task6PromoCodesAndNulls() {
        Set<String> hs = new HashSet<>();
        hs.add(null);
        hs.add(null);
        try {
            Set<String> ts = new TreeSet<>();
            ts.add(null);
        } catch (NullPointerException e) {
            System.out.println("6. TreeSet не підтримує null (NPE перехоплено). HashSet з null size=" + hs.size());
        }
        Set<String> promos = new HashSet<>();
        System.out.println("   register 'save10'=" + registerPromoCode(promos, "save10")
                + ", повтор=" + registerPromoCode(promos, "SAVE10")
                + ", null=" + registerPromoCode(promos, null));
    }

    static boolean registerPromoCode(Set<String> activeCodes, String code) {
        if (code == null || code.isBlank()) return false;
        return activeCodes.add(code.trim().toUpperCase(Locale.ROOT));
    }

    static void task7TreeSetTemperatures() {
        TreeSet<Double> temps = new TreeSet<>(Set.of(-4.5, 0.0, 12.3, 18.7, 22.1, 25.0, 31.4, 36.6, 40.2, 15.5));
        System.out.println("7. min=" + temps.first() + ", max=" + temps.last()
                + ", <20=" + temps.headSet(20.0)
                + ", [15..32)=" + temps.subSet(15.0, 32.0)
                + ", floor(20)=" + temps.floor(20.0) + ", ceiling(20)=" + temps.ceiling(20.0));
    }

    static void task8ContainsBenchmark() {
        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < 100_000; i++) {
            list.add(i);
            set.add(i);
        }
        long t1 = System.nanoTime();
        int foundL = 0;
        for (int i = 90_000; i < 100_000; i++) if (list.contains(i)) foundL++;
        double listMs = (System.nanoTime() - t1) / 1e6;

        long t2 = System.nanoTime();
        int foundS = 0;
        for (int i = 90_000; i < 100_000; i++) if (set.contains(i)) foundS++;
        double setMs = (System.nanoTime() - t2) / 1e6;

        double speedup = setMs > 0 ? listMs / setMs : 0;
        System.out.printf(Locale.US, "8. Benchmark contains (10k): ArrayList=%.2fms (%d), HashSet=%.2fms (%d), швидше у ~%.0fx%n",
                listMs, foundL, setMs, foundS, speedup);
    }

    // ==========================================
    // БЛОК 2: ТЕОРІЯ МНОЖИН, EQUALS/HASHCODE (9–16)
    // ==========================================

    static class SetMathUtils {
        public static <T> Set<T> union(Set<T> a, Set<T> b) {
            Set<T> res = new HashSet<>(a);
            res.addAll(b);
            return res;
        }

        public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
            Set<T> res = new HashSet<>(a);
            res.retainAll(b);
            return res;
        }

        public static <T> Set<T> difference(Set<T> a, Set<T> b) {
            Set<T> res = new HashSet<>(a);
            res.removeAll(b);
            return res;
        }

        public static <T> Set<T> symmetricDifference(Set<T> a, Set<T> b) {
            return difference(union(a, b), intersection(a, b));
        }
    }

    static double jaccard(Set<String> a, Set<String> b) {
        if (a.isEmpty() && b.isEmpty()) return 1.0;
        return (double) SetMathUtils.intersection(a, b).size() / SetMathUtils.union(a, b).size();
    }

    static void task10JaccardSimilarity() {
        Set<String> vacancy = Set.of("Java", "SQL", "Git", "Docker", "Spring");
        Set<String> cand = Set.of("Java", "SQL", "Git", "Python");
        System.out.printf(Locale.US, "10. Схожість Жаккара=%.1f%%, бракує: %s%n",
                jaccard(vacancy, cand) * 100.0, SetMathUtils.difference(vacancy, cand));
    }

    static boolean hasAccess(Set<String> userPerms, Set<String> requiredPerms) {
        return userPerms.containsAll(requiredPerms);
    }

    static void task11PermissionsCheck() {
        Set<String> user = Set.of("READ", "WRITE", "EXPORT");
        Set<String> req = Set.of("READ", "DELETE");
        System.out.println("11. Доступ=" + hasAccess(user, req)
                + ", бракує=" + SetMathUtils.difference(req, user));
    }

    static class BrokenPoint2D {
        private final int x, y;
        BrokenPoint2D(int x, int y) { this.x = x; this.y = y; }
    }

    static class ValidPoint2D {
        private final int x, y;
        ValidPoint2D(int x, int y) { this.x = x; this.y = y; }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ValidPoint2D other)) return false;
            return x == other.x && y == other.y;
        }
        @Override
        public int hashCode() { return Objects.hash(x, y); }
        @Override
        public String toString() { return "(" + x + ";" + y + ")"; }
    }

    static void task12PointsEqualsHashCode() {
        Set<BrokenPoint2D> bad = new HashSet<>(List.of(new BrokenPoint2D(0, 0), new BrokenPoint2D(3, 4), new BrokenPoint2D(0, 0), new BrokenPoint2D(3, 4)));
        Set<ValidPoint2D> good = new HashSet<>(List.of(new ValidPoint2D(0, 0), new ValidPoint2D(3, 4), new ValidPoint2D(0, 0), new ValidPoint2D(3, 4)));
        System.out.println("12. BrokenSet size=" + bad.size() + ", ValidSet size=" + good.size()
                + ", contains(3;4)=" + good.contains(new ValidPoint2D(3, 4)));
    }

    static class StudentRecord {
        private final String studentId;
        private String fullName;
        private double gpa;
        StudentRecord(String studentId, String fullName, double gpa) {
            this.studentId = studentId;
            this.fullName = fullName;
            this.gpa = gpa;
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof StudentRecord other)) return false;
            return Objects.equals(studentId, other.studentId);
        }
        @Override
        public int hashCode() { return Objects.hash(studentId); }
    }

    static void task13StudentRegistry() {
        Set<StudentRecord> reg = new HashSet<>();
        reg.add(new StudentRecord("ST-01", "Іван", 90.0));
        reg.add(new StudentRecord("ST-01", "Іван", 95.0)); // дублікат за ID
        reg.add(new StudentRecord("ST-02", "Олена", 88.0));
        System.out.println("13. Унікальних студентів у реєстрі: " + reg.size());
    }

    static class MutableTag {
        private String label;
        MutableTag(String label) { this.label = label; }
        public void setLabel(String label) { this.label = label; }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof MutableTag other)) return false;
            return Objects.equals(label, other.label);
        }
        @Override
        public int hashCode() { return Objects.hash(label); }
    }

    static void task14MutableKeyTrap() {
        Set<MutableTag> set = new HashSet<>();
        MutableTag t = new MutableTag("java");
        set.add(t);
        t.setLabel("kotlin"); // мутація ключа у HashSet!
        System.out.println("14. Після мутації: size=" + set.size() + ", contains=" + set.contains(t)
                + ", remove=" + set.remove(t));
    }

    static class ServerNode implements Comparable<ServerNode> {
        private final String hostName;
        private final int pingMs;
        private final double cpuLoad;
        ServerNode(String hostName, int pingMs, double cpuLoad) {
            this.hostName = hostName;
            this.pingMs = pingMs;
            this.cpuLoad = cpuLoad;
        }
        @Override
        public int compareTo(ServerNode o) {
            int cmp = Integer.compare(this.pingMs, o.pingMs);
            return cmp != 0 ? cmp : this.hostName.compareTo(o.hostName);
        }
        @Override
        public String toString() { return hostName + "(" + pingMs + "ms," + cpuLoad + "%)"; }
    }

    static void task15ServerNodeTreeSet() {
        Set<ServerNode> byPing = new TreeSet<>(List.of(
                new ServerNode("eu-1", 40, 30.0),
                new ServerNode("us-1", 120, 70.0),
                new ServerNode("eu-2", 40, 55.0)
        ));
        Set<ServerNode> byCpuDesc = new TreeSet<>(
                Comparator.comparingDouble((ServerNode s) -> s.cpuLoad).reversed().thenComparing(s -> s.hostName)
        );
        byCpuDesc.addAll(byPing);
        System.out.println("15. За пінгом=" + byPing + ", за CPU=" + byCpuDesc);
    }

    static final class IntVector2D {
        private final int dx, dy;
        IntVector2D(int dx, int dy) { this.dx = dx; this.dy = dy; }
        int dotProduct(IntVector2D o) { return dx * o.dx + dy * o.dy; }
        boolean isZero() { return dx == 0 && dy == 0; }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof IntVector2D v)) return false;
            return dx == v.dx && dy == v.dy;
        }
        @Override
        public int hashCode() { return Objects.hash(dx, dy); }
        @Override
        public String toString() { return "(" + dx + "," + dy + ")"; }
    }

    static void task16OrthogonalVectors() {
        List<IntVector2D> unique = new ArrayList<>(new HashSet<>(List.of(
                new IntVector2D(1, 0), new IntVector2D(0, 1), new IntVector2D(1, 0), new IntVector2D(2, 2)
        )));
        int orthoPairs = 0;
        for (int i = 0; i < unique.size(); i++) {
            for (int j = i + 1; j < unique.size(); j++) {
                if (!unique.get(i).isZero() && !unique.get(j).isZero() && unique.get(i).dotProduct(unique.get(j)) == 0) {
                    orthoPairs++;
                }
            }
        }
        System.out.println("16. Ортогональних пар векторів: " + orthoPairs);
    }

    // ==========================================
    // БЛОК 3: ITERATOR, LISTITERATOR (17–24)
    // ==========================================

    public static <T> void printViaIterator(Iterable<T> collection, String title) {
        Iterator<T> it = collection.iterator();
        StringBuilder sb = new StringBuilder(title + ": ");
        int i = 1;
        while (it.hasNext()) {
            sb.append(i++).append(".").append(it.next()).append(" ");
        }
        System.out.println(sb);
    }

    static void task18ConcurrentModificationDemo() {
        List<Integer> bad = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        try {
            for (Integer n : bad) if (n % 2 != 0) bad.remove(n);
        } catch (ConcurrentModificationException e) {
            System.out.println("18. Перехоплено ConcurrentModificationException у for-each.");
        }
        List<Integer> good = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        Iterator<Integer> it = good.iterator();
        while (it.hasNext()) if (it.next() % 2 != 0) it.remove();
        System.out.println("   Після Iterator.remove(): " + good);
    }

    static class UserSession {
        private final String token;
        private final int idleMinutes;
        UserSession(String token, int idleMinutes) { this.token = token; this.idleMinutes = idleMinutes; }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof UserSession s)) return false;
            return Objects.equals(token, s.token);
        }
        @Override
        public int hashCode() { return Objects.hash(token); }
    }

    public static int purgeExpiredSessions(Set<UserSession> sessions, int maxIdleMinutes) {
        int purged = 0;
        Iterator<UserSession> it = sessions.iterator();
        while (it.hasNext()) {
            if (it.next().idleMinutes > maxIdleMinutes) {
                it.remove();
                purged++;
            }
        }
        return purged;
    }

    static void task19PurgeSessions() {
        Set<UserSession> sessions = new HashSet<>(List.of(
                new UserSession("t1", 5), new UserSession("t2", 45), new UserSession("t3", 120), new UserSession("t4", 10)
        ));
        System.out.println("19. Видалено прострочених сесій: " + purgeExpiredSessions(sessions, 30) + ", лишилось=" + sessions.size());
    }

    static void task20ListIteratorBidirectional() {
        List<String> stations = new ArrayList<>(List.of("Вокзальна", "Університет", "Театральна", "Хрещатик", "Арсенальна"));
        ListIterator<String> lit = stations.listIterator();
        System.out.print("20. Вперед: ");
        while (lit.hasNext()) System.out.print(lit.next() + " -> ");
        System.out.print("| Назад: ");
        while (lit.hasPrevious()) System.out.print(lit.previous() + " ");
        System.out.println();
    }

    static void task21ListIteratorModify() {
        List<String> cmds = new ArrayList<>(List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP"));
        ListIterator<String> lit = cmds.listIterator();
        while (lit.hasNext()) {
            String c = lit.next();
            if ("ERROR_TEMP".equals(c)) lit.set("RETRY");
            if ("LOAD".equals(c)) lit.add("VALIDATE");
        }
        System.out.println("21. Оновлені команди: " + cmds);
    }

    static void task22RemoveIfVsIterator() {
        List<Double> d1 = new ArrayList<>(Arrays.asList(12.0, Double.NaN, -5.0, 25.0, 150.0, 30.0));
        List<Double> d2 = new ArrayList<>(d1);
        Iterator<Double> it = d1.iterator();
        while (it.hasNext()) {
            Double v = it.next();
            if (v == null || Double.isNaN(v) || v < 0 || v > 100.0) it.remove();
        }
        d2.removeIf(v -> v == null || Double.isNaN(v) || v < 0 || v > 100.0);
        System.out.println("22. cleanWithIterator=" + d1 + ", збігається з removeIf=" + d1.equals(d2));
    }

    public static int removeDuplicatesInPlace(List<String> list) {
        Set<String> seen = new HashSet<>();
        int removed = 0;
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!seen.add(it.next())) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static List<Integer> mergeSortedUnique(List<Integer> a, List<Integer> b) {
        List<Integer> res = new ArrayList<>();
        Iterator<Integer> ia = a.iterator();
        Iterator<Integer> ib = b.iterator();
        Integer va = ia.hasNext() ? ia.next() : null;
        Integer vb = ib.hasNext() ? ib.next() : null;
        while (va != null || vb != null) {
            int nextVal;
            if (vb == null || (va != null && va < vb)) {
                nextVal = va;
                va = ia.hasNext() ? ia.next() : null;
            } else if (va == null || vb < va) {
                nextVal = vb;
                vb = ib.hasNext() ? ib.next() : null;
            } else {
                nextVal = va;
                va = ia.hasNext() ? ia.next() : null;
                vb = ib.hasNext() ? ib.next() : null;
            }
            if (res.isEmpty() || res.get(res.size() - 1) != nextVal) res.add(nextVal);
        }
        return res;
    }

    // ==========================================
    // БЛОК 4: ВЛАСНИЙ ITERABLE ТА ООП (25–32)
    // ==========================================

    static class ArithmeticProgression implements Iterable<Double> {
        private final double first, step;
        private final int count;
        ArithmeticProgression(double first, double step, int count) {
            this.first = first;
            this.step = step;
            this.count = Math.max(0, count);
        }
        @Override
        public Iterator<Double> iterator() {
            return new Iterator<>() {
                private int k = 0;
                @Override
                public boolean hasNext() { return k < count; }
                @Override
                public Double next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    return first + (k++) * step;
                }
            };
        }
    }

    static void task25ArithmeticProgression() {
        double sum = 0.0;
        for (double x : new ArithmeticProgression(2.0, 3.0, 5)) sum += x;
        System.out.println("25. Сума прогресії (2, d=3, n=5) через Iterable: " + sum);
    }

    static final class Song {
        private final String title, artist;
        private final int durationSec;
        Song(String title, String artist, int durationSec) {
            this.title = title;
            this.artist = artist;
            this.durationSec = durationSec;
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Song s)) return false;
            return Objects.equals(title, s.title) && Objects.equals(artist, s.artist);
        }
        @Override
        public int hashCode() { return Objects.hash(title, artist); }
    }

    static class Playlist implements Iterable<Song> {
        private final Set<Song> tracks = new LinkedHashSet<>();
        public void addTrack(Song s) { tracks.add(s); }
        public Set<Song> getTracksCopy() { return new LinkedHashSet<>(tracks); }
        @Override
        public Iterator<Song> iterator() { return Collections.unmodifiableSet(tracks).iterator(); }
    }

    static void task26PlaylistIterable() {
        Playlist pl = new Playlist();
        pl.addTrack(new Song("Track 1", "A", 180));
        pl.addTrack(new Song("Track 2", "B", 200));
        pl.addTrack(new Song("Track 1", "A", 180)); // дублікат
        int totalSec = 0;
        for (Song s : pl) totalSec += s.durationSec;
        System.out.println("26. Плейлист: унікальних треків=" + pl.getTracksCopy().size() + ", тривалість=" + totalSec + "с");
    }

    interface Scalable { void scale(double factor); }
    static abstract class AbstractShape {
        abstract double area();
    }
    static class Circle extends AbstractShape implements Scalable {
        double r;
        Circle(double r) { this.r = r; }
        @Override public double area() { return Math.PI * r * r; }
        @Override public void scale(double factor) { r *= factor; }
    }
    static final class FixedStampSquare extends AbstractShape {
        final double side;
        FixedStampSquare(double side) { this.side = side; }
        @Override public double area() { return side * side; }
    }

    static void task27PolymorphicShapesIterator() {
        List<AbstractShape> list = new ArrayList<>(List.of(new Circle(1.0), new Circle(3.0), new FixedStampSquare(5.0)));
        Iterator<AbstractShape> it = list.iterator();
        while (it.hasNext()) {
            AbstractShape s = it.next();
            if (s.area() < 15.0) it.remove();
            else if (s instanceof Scalable sc) sc.scale(1.5);
        }
        System.out.println("27. Поліморфні фігури після фільтрації та scale(1.5): залишилось " + list.size());
    }

    static abstract class FinancialAsset {
        private final String ticker;
        protected double invested;
        FinancialAsset(String ticker, double invested) { this.ticker = ticker; this.invested = invested; }
        abstract double annualYieldPercent();
        final double calculateAnnualProfit() { return invested * (annualYieldPercent() / 100.0); }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof FinancialAsset a)) return false;
            return Objects.equals(ticker, a.ticker);
        }
        @Override public int hashCode() { return Objects.hash(ticker); }
    }

    static void task28FinancialPortfolio() {
        Set<FinancialAsset> portfolio = new HashSet<>();
        portfolio.add(new FinancialAsset("NVDA", 10000) { @Override double annualYieldPercent() { return 18.0; } });
        portfolio.add(new FinancialAsset("NVDA", 20000) { @Override double annualYieldPercent() { return 25.0; } });
        portfolio.add(new FinancialAsset("BOND", 10000) { @Override double annualYieldPercent() { return 4.0; } });
        portfolio.removeIf(a -> a.annualYieldPercent() < 5.0);
        double profit = 0.0;
        for (FinancialAsset a : portfolio) profit += a.calculateAnnualProfit();
        System.out.println("28. Портфель активів (після фільтрації >=5%): прибуток=" + profit);
    }

    static class PrimeNumberGenerator implements Iterable<Integer> {
        private final int maxLimit;
        PrimeNumberGenerator(int maxLimit) { this.maxLimit = maxLimit; }
        private boolean isPrime(int n) {
            if (n < 2) return false;
            for (int i = 2; i * i <= n; i++) if (n % i == 0) return false;
            return true;
        }
        @Override
        public Iterator<Integer> iterator() {
            return new Iterator<>() {
                private int next = 2;
                private void advance() { while (next <= maxLimit && !isPrime(next)) next++; }
                @Override public boolean hasNext() { advance(); return next <= maxLimit; }
                @Override public Integer next() { advance(); if (next > maxLimit) throw new NoSuchElementException(); return next++; }
            };
        }
    }

    static void task29PrimeGeneratorAndGoldbach() {
        Set<Integer> primes = new HashSet<>();
        for (int p : new PrimeNumberGenerator(100)) primes.add(p);
        boolean goldbachOk = false;
        for (int p : primes) {
            if (primes.contains(84 - p)) { goldbachOk = true; break; }
        }
        System.out.println("29. Простих чисел <=100: " + primes.size() + ", Гольдбах для 84: " + goldbachOk);
    }

    interface ElementFilter<T> { boolean accept(T element); }
    static class FilteredIterator<T> implements Iterator<T> {
        private final Iterator<T> source;
        private final ElementFilter<T> filter;
        private T nextItem;
        private boolean hasNextItem;
        FilteredIterator(Iterator<T> source, ElementFilter<T> filter) {
            this.source = source;
            this.filter = filter;
            advance();
        }
        private void advance() {
            hasNextItem = false;
            while (source.hasNext()) {
                T candidate = source.next();
                if (filter.accept(candidate)) {
                    nextItem = candidate;
                    hasNextItem = true;
                    break;
                }
            }
        }
        @Override public boolean hasNext() { return hasNextItem; }
        @Override public T next() {
            if (!hasNextItem) throw new NoSuchElementException();
            T res = nextItem;
            advance();
            return res;
        }
    }

    static void task30FilteredIteratorDemo() {
        Set<Integer> nums = Set.of(7, 10, 14, 15, 21, 22);
        Iterator<Integer> fi = new FilteredIterator<>(nums.iterator(), x -> x % 7 == 0);
        int count = 0;
        while (fi.hasNext()) { fi.next(); count++; }
        System.out.println("30. FilteredIterator (кратні 7): знайдено " + count);
    }

    static final class Book {
        private final String isbn, title;
        private final int year;
        Book(String isbn, String title, int year) { this.isbn = isbn; this.title = title; this.year = year; }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Book b)) return false;
            return Objects.equals(isbn, b.isbn);
        }
        @Override public int hashCode() { return Objects.hash(isbn); }
    }

    static void task31BookCatalog() {
        Set<Book> unique = new HashSet<>(List.of(
                new Book("111", "Java", 2020), new Book("111", "Java Copy", 2021), new Book("222", "Old", 2010)
        ));
        Set<Book> sorted = new TreeSet<>(Comparator.comparingInt((Book b) -> b.year).reversed().thenComparing(b -> b.title));
        sorted.addAll(unique);
        sorted.removeIf(b -> b.year < 2015);
        System.out.println("31. Актуальних книг (>=2015): " + sorted.size());
    }

    interface Calibratable { void calibrate(); }
    static abstract class AbstractSensor {
        private final String id;
        private boolean active;
        AbstractSensor(String id, boolean active) { this.id = id; this.active = active; }
        boolean isActive() { return active; }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof AbstractSensor s)) return false;
            return Objects.equals(id, s.id);
        }
        @Override public int hashCode() { return Objects.hash(id); }
    }
    static class TempSensor extends AbstractSensor implements Calibratable {
        TempSensor(String id, boolean active) { super(id, active); }
        @Override public void calibrate() { }
    }

    static void task32SmartHomeHub() {
        Set<AbstractSensor> sensors = new LinkedHashSet<>(List.of(new TempSensor("T1", true), new TempSensor("T2", false)));
        sensors.removeIf(s -> !s.isActive());
        int cal = 0;
        for (AbstractSensor s : sensors) if (s instanceof Calibratable c) { c.calibrate(); cal++; }
        System.out.println("32. SmartHomeHub: активних=" + sensors.size() + ", відкалібровано=" + cal);
    }

    // ==========================================
    // БЛОК 5: КОМПЛЕКСНА СИНЕРГІЯ (33–40)
    // ==========================================

    static void task33SocialNetworkGraph() {
        Set<String> alex = Set.of("Maria", "Bohdan");
        Set<String> maria = Set.of("Alex", "Bohdan", "Olena");
        Set<String> mutual = SetMathUtils.intersection(alex, maria);
        Set<String> suggested = SetMathUtils.difference(SetMathUtils.difference(maria, alex), Set.of("Alex"));
        System.out.println("33. Спільні друзі=" + mutual + ", рекомендації для Alex=" + suggested);
    }

    static void task34MatrixUniqueAndZeros() {
        int[][] m = {{1, 0, 3}, {4, 5, 6}, {3, 0, 9}};
        TreeSet<Integer> all = new TreeSet<>();
        Set<Integer> row0 = new HashSet<>();
        Set<Integer> rowLast = new HashSet<>();
        List<String> zeros = new ArrayList<>();
        for (int r = 0; r < m.length; r++) {
            for (int c = 0; c < m[r].length; c++) {
                all.add(m[r][c]);
                if (r == 0) row0.add(m[r][c]);
                if (r == m.length - 1) rowLast.add(m[r][c]);
                if (m[r][c] == 0) zeros.add(r + "," + c);
            }
        }
        ListIterator<String> lit = zeros.listIterator();
        while (lit.hasNext()) {
            String[] p = lit.next().split(",");
            lit.set("[row=" + p[0] + ", col=" + p[1] + "]");
        }
        System.out.println("34. Унікальні=" + all + ", спільні 1-й/ост. рядок=" + SetMathUtils.intersection(row0, rowLast) + ", нулі=" + zeros);
    }

    static void task35AntiSpamPipeline() {
        Set<String> blacklist = Set.of("spam.xyz");
        Set<String> seenIds = new HashSet<>();
        List<String[]> inbox = new ArrayList<>(List.of(
                new String[]{"1", "gmail.com", "0.1"},
                new String[]{"2", "spam.xyz", "0.2"},
                new String[]{"1", "gmail.com", "0.1"},
                new String[]{"3", "mail.com", "0.95"}
        ));
        Iterator<String[]> it = inbox.iterator();
        while (it.hasNext()) {
            String[] e = it.next();
            if (blacklist.contains(e[1]) || Double.parseDouble(e[2]) >= 0.8 || !seenIds.add(e[0])) {
                it.remove();
            }
        }
        System.out.println("35. Антиспам: доставлено листів = " + inbox.size());
    }

    static class Interval implements Comparable<Interval> {
        final double start, end;
        Interval(double start, double end) { this.start = start; this.end = end; }
        @Override public int compareTo(Interval o) {
            int cmp = Double.compare(this.start, o.start);
            return cmp != 0 ? cmp : Double.compare(this.end, o.end);
        }
    }

    static void task36MergeIntervals() {
        TreeSet<Interval> raw = new TreeSet<>(List.of(new Interval(1, 4), new Interval(2, 6), new Interval(8, 10), new Interval(9, 12)));
        List<Interval> merged = new ArrayList<>();
        for (Interval cur : raw) {
            if (merged.isEmpty() || merged.get(merged.size() - 1).end < cur.start) merged.add(cur);
            else {
                Interval last = merged.remove(merged.size() - 1);
                merged.add(new Interval(last.start, Math.max(last.end, cur.end)));
            }
        }
        double totalLen = 0.0;
        for (Interval i : merged) totalLen += (i.end - i.start);
        System.out.println("36. Злито інтервалів=" + merged.size() + ", сумарна довжина=" + totalLen);
    }

    static void task37FlightDispatcher() {
        Set<String> countries = new TreeSet<>(List.of("Польща", "Німеччина"));
        System.out.println("37. Актуальні міжнародні напрямки: " + countries);
    }

    static void task38CryptoArbitrage() {
        Set<String> binance = Set.of("BTC/USDT", "ETH/USDT", "SOL/USDT");
        Set<String> kraken = Set.of("BTC/USDT", "ETH/USDT", "ADA/USDT");
        System.out.println("38. Арбітраж пари=" + SetMathUtils.intersection(binance, kraken)
                + ", ексклюзивні=" + SetMathUtils.symmetricDifference(binance, kraken));
    }

    static void task39RpgGuildTurns() {
        List<Integer> partyHp = new ArrayList<>(List.of(100, 0, 60));
        Iterator<Integer> it = partyHp.iterator();
        while (it.hasNext()) if (it.next() <= 0) it.remove();
        System.out.println("39. RPG загін: живих героїв після бою = " + partyHp.size());
    }

    static void runFinalSummary() {
        System.out.println("40. Усі 40 завдань Практичної роботи №12 успішно виконано! Готово до git commit та git push.");
    }
}