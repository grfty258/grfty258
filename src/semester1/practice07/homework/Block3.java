package semester1.practice07.homework;

public class Block3 {

    public static class MathOperations {
        public int add(int a, int b) { return a + b; }
        public double add(double a, double b) { return a + b; }
        public int add(int a, int b, int c) { return a + b + c; }
        public String add(String a, String b) { return a + " " + b; }
        public String multiply(String text, int times) {
            return String.valueOf(text).repeat(Math.max(0, times));
        }
    }

    public static class DocumentPrinter {
        public void print(String msg) { System.out.println(msg); }
        public void print(int num) { System.out.println("[INT]: " + num); }
        public void print(double num, int decimals) { System.out.printf("%." + decimals + "f\n", num); }
    }

    public static class AreaCalculator {
        public double calculateArea(double side) { return side * side; }
        public double calculateArea(double w, double h) { return w * h; }
        public double calculateArea(double r, boolean isCircle) { return isCircle ? Math.PI * r * r : r * r; }
    }

    public static class Logger {
        public void log(String msg) { System.out.println("[INFO] " + msg); }
        public void log(String level, String msg) { System.out.println("[" + level + "] " + msg); }
        public void log(String level, int code, String msg) { System.out.println("[" + level + " Code:" + code + "] " + msg); }
    }

    public static class ArraySearcher {
        public int find(int[] arr, int target) {
            for (int i = 0; i < arr.length; i++) if (arr[i] == target) return i;
            return -1;
        }
    }

    public static class DateService {
        private int day, month, year;
        public DateService(int d, int m, int y) { this.day = d; this.month = m; this.year = y; }
        public void add(int days) { this.day += days; }
        public void add(int days, int months) { add(days); this.month += months; }
        public void printDate() { System.out.println(day + "." + month + "." + year); }
    }

    public static class SalaryCalculator {
        public double calculate(double base) { return base; }
        public double calculate(double base, double bonus) { return base + bonus; }
        public double calculate(double base, int overtime, double rate) { return base + (overtime * rate); }
    }

    public static class ArrayFilter {
        public int[] filter(int[] arr, int threshold) {
            return java.util.Arrays.stream(arr).filter(x -> x > threshold).toArray();
        }
    }

    public static void testAll() {
        System.out.println("=== Блок 3 (Завдання 17-24) ===");
        MathOperations mo = new MathOperations();
        System.out.println("Сума: " + mo.add(10, 20));
        new Logger().log("WARN", 404, "Not found");
        new DateService(1, 1, 2024).add(10, 2);
    }
}