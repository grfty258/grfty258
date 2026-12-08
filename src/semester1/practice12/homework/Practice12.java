package semester1.practice12.homework;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Practice12 {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИЧНА РОБОТА №12 ===\n");

        System.out.println("--- Блок 1: Множини (HashSet, LinkedHashSet, TreeSet) та дедуплікація ---");
        Set<String> langs = new HashSet<>();
        System.out.println("Додаємо Java: " + langs.add("Java"));
        System.out.println("Додаємо Python: " + langs.add("Python"));
        System.out.println("Додаємо C++: " + langs.add("C++"));
        System.out.println("Додаємо Java повторно: " + langs.add("Java"));
        System.out.println("Додаємо Kotlin: " + langs.add("Kotlin"));
        System.out.println("Розмір HashSet: " + langs.size());
        langs.remove("C++");
        System.out.println("Множина мов після видалення C++: " + langs);

        List<String> rawLogs = Arrays.asList(
                "192.168.1.10", "10.0.0.1", "192.168.1.10", "172.16.0.1", "192.168.1.10", "10.0.0.1"
        );
        List<String> uniqueLogs = deduplicatePreserveOrder(rawLogs);
        System.out.println("Вичаткові логи: " + rawLogs.size() + " шт.");
        System.out.println("Очищені логи (збережено порядок): " + uniqueLogs);

        System.out.println("\n--- Блок 2: Операції над множинами та equals/hashCode ---");
        Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> setB = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));

        System.out.println("Множина A: " + setA);
        System.out.println("Множина B: " + setB);
        System.out.println("Об'єднання (A U B): " + union(setA, setB));
        System.out.println("Перетин (A ∩ B): " + intersection(setA, setB));
        System.out.println("Різниця (A \\ B): " + difference(setA, setB));

        Set<ValidPoint2D> pointSet = new HashSet<>();
        pointSet.add(new ValidPoint2D(3, 4));
        pointSet.add(new ValidPoint2D(3, 4));
        System.out.println("Розмір HashSet із коректними точками (дублікат відхилено): " + pointSet.size());

        System.out.println("\n--- Блок 3: Безпечний обхід та ітератори ---");
        List<String> stations = new ArrayList<>(Arrays.asList("Вокзальна", "Університет", "Театральна", "Хрещатик"));

        System.out.println("Прямий маршрут:");
        ListIterator<String> lit = stations.listIterator();
        while (lit.hasNext()) {
            System.out.println("  [" + lit.nextIndex() + "] " + lit.next());
        }

        System.out.println("Зворотний маршрут:");
        while (lit.hasPrevious()) {
            System.out.println("  [" + lit.previousIndex() + "] " + lit.previous());
        }

        List<Double> sensorReadings = new ArrayList<>(Arrays.asList(12.5, -5.0, Double.NaN, 45.2, 105.0, 88.1));
        System.out.println("Показники датчиків до очищення: " + sensorReadings);
        sensorReadings.removeIf(v -> v == null || Double.isNaN(v) || v < 0 || v > 100.0);
        System.out.println("Показники після removeIf(): " + sensorReadings);

        System.out.println("\n--- Блок 4: Власний Iterable та Поліморфна колекція ---");
        System.out.print("Елементи власної прогресії (for-each): ");
        for (double val : new SimpleProgression(2.0, 3.0, 5)) {
            System.out.print(val + " ");
        }
        System.out.println();

        List<AbstractShape> shapes = new ArrayList<>();
        shapes.add(new Circle(5.0));
        shapes.add(new Rectangle(2.0, 3.0));
        shapes.add(new Circle(1.0));

        Iterator<AbstractShape> shapeIt = shapes.iterator();
        while (shapeIt.hasNext()) {
            AbstractShape shape = shapeIt.next();
            if (shape.area() < 10.0) {
                shapeIt.remove();
            }
        }
        System.out.println("Фігури з площею >= 10.0 (залишилось): " + shapes.size());

        System.out.println("\n--- Блок 5: Фінальний інтеграційний підсумок ---");
        runFinalSummary();
    }

    public static List<String> deduplicatePreserveOrder(List<String> input) {
        return new ArrayList<>(new LinkedHashSet<>(input));
    }

    public static <T> Set<T> union(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }

    public static <T> Set<T> difference(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }

    public static void runFinalSummary() {
        List<UserAccount> rawUsers = Arrays.asList(
                new UserAccount("USR-01", "Alex"),
                new UserAccount("USR-02", "Maria"),
                new UserAccount("USR-01", "Alex Duplicate"),
                new UserAccount("USR-03", "Bohdan")
        );

        Set<UserAccount> uniqueUsers = new HashSet<>(rawUsers);
        System.out.println("Унікальних користувачів (HashSet): " + uniqueUsers.size());

        Iterator<UserAccount> it = uniqueUsers.iterator();
        while (it.hasNext()) {
            UserAccount user = it.next();
            if (user.getId().equals("USR-02")) {
                it.remove();
            }
        }
        System.out.println("Після безпечного видалення через Iterator.remove(): " + uniqueUsers);
    }
}

class ValidPoint2D {
    private final int x;
    private final int y;

    public ValidPoint2D(int x, int y) {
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
        if (!(o instanceof ValidPoint2D other)) return false;
        return this.x == other.x && this.y == other.y;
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

class SimpleProgression implements Iterable<Double> {
    private final double start;
    private final double step;
    private final int count;

    public SimpleProgression(double start, double step, int count) {
        this.start = start;
        this.step = step;
        this.count = count;
    }

    @Override
    public Iterator<Double> iterator() {
        return new Iterator<>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < count;
            }

            @Override
            public Double next() {
                if (!hasNext()) throw new NoSuchElementException();
                double value = start + index * step;
                index++;
                return value;
            }
        };
    }
}

abstract class AbstractShape {
    public abstract double area();
}

class Circle extends AbstractShape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends AbstractShape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}

class UserAccount {
    private final String id;
    private final String name;

    public UserAccount(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserAccount user)) return false;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "UserAccount{id='" + id + "', name='" + name + "'}";
    }
}