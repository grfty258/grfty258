package semester1.practice07.homework;

public class Block1 {

    public static class Book {
        private String title;
        private String author;
        private int year;
        private double price;

        public Book() { this("Невідомо", "Невідомий", 2000, 0.0); }
        public Book(String title, String author, int year, double price) {
            this.title = title;
            this.author = author;
            this.year = (year < 0) ? 2000 : year;
            this.price = (price < 0.0) ? 0.0 : price;
        }
        public void printInfo() {
            System.out.println("Книга: \"" + title + "\", Автор: " + author + ", Рік: " + year + ", Ціна: " + price + " грн");
        }
    }

    public static class Student {
        private String name;
        private int age;
        private double gpa;

        public Student(String name, int age, double gpa) {
            this.name = name;
            this.age = (age < 15 || age > 80) ? 18 : age;
            this.gpa = (gpa < 0.0 || gpa > 5.0) ? 0.0 : gpa;
        }
        public boolean isHonorStudent() { return this.gpa >= 4.5; }
        public void printStudent() {
            System.out.println("Студент: " + name + ", Вік: " + age + ", GPA: " + gpa + " (" + (isHonorStudent() ? "Відмінник" : "Звичайний") + ")");
        }
    }

    public static class BankAccount {
        private String accountNumber;
        private String ownerName;
        private double balance;

        public BankAccount(String accountNumber, String ownerName, double initialBalance) {
            this.accountNumber = accountNumber;
            this.ownerName = ownerName;
            this.balance = (initialBalance < 0) ? 0.0 : initialBalance;
        }
        public void deposit(double amount) { if (amount > 0) balance += amount; }
        public boolean withdraw(double amount) {
            if (amount > 0 && balance >= amount) { balance -= amount; return true; }
            return false;
        }
        public void printAccount() {
            System.out.println("Рахунок: " + accountNumber + " | Власник: " + ownerName + " | Баланс: " + balance + " грн");
        }
    }

    public static class Point2D {
        private double x, y;
        public Point2D() { this(0.0, 0.0); }
        public Point2D(double x, double y) { this.x = x; this.y = y; }
        public double distanceToOrigin() { return Math.sqrt(x * x + y * y); }
        public double distanceTo(double targetX, double targetY) {
            double dx = this.x - targetX, dy = this.y - targetY;
            return Math.sqrt(dx * dx + dy * dy);
        }
        public void printPoint() { System.out.println("Point(" + x + "; " + y + ")"); }
    }

    public static class Product {
        private String name, category;
        private double price;
        private int quantity;

        public Product(String name, double price, int quantity, String category) {
            this.name = name;
            this.price = price < 0 ? 0.0 : price;
            this.quantity = quantity < 0 ? 0 : quantity;
            this.category = category;
        }
        public double getTotalValue() { return price * quantity; }
        public void applyDiscount(double percent) { if (percent >= 0 && percent <= 100) price -= price * (percent / 100.0); }
        public void printProduct() { System.out.println("Товар: " + name + " | Ціна: " + price + " | К-сть: " + quantity); }
    }

    public static class Time {
        private int hours, minutes, seconds;

        public Time(int hours, int minutes, int seconds) {
            this.hours = (hours >= 0 && hours <= 23) ? hours : 0;
            this.minutes = (minutes >= 0 && minutes <= 59) ? minutes : 0;
            this.seconds = (seconds >= 0 && seconds <= 59) ? seconds : 0;
        }
        public void tick() {
            if (++seconds == 60) { seconds = 0; if (++minutes == 60) { minutes = 0; if (++hours == 24) hours = 0; } }
        }
        public String toUniversalString() { return String.format("%02d:%02d:%02d", hours, minutes, seconds); }
    }

    public static class Rectangle {
        private double width, height;
        public Rectangle() { this(1.0, 1.0); }
        public Rectangle(double size) { this(size, size); }
        public Rectangle(double width, double height) {
            this.width = width <= 0 ? 1.0 : width;
            this.height = height <= 0 ? 1.0 : height;
        }
        public double getArea() { return width * height; }
        public boolean isSquare() { return width == height; }
    }

    public static class Employee {
        private int id;
        private String fullName, position;
        private double monthlySalary;

        public Employee(int id, String fullName, String position, double monthlySalary) {
            this.id = id; this.fullName = fullName; this.position = position; this.monthlySalary = monthlySalary;
        }
        public void raiseSalary(double percent) { monthlySalary += monthlySalary * (percent / 100.0); }
        public void printBadge() { System.out.println("ID: " + id + " | " + fullName + " | ЗП: " + monthlySalary); }
    }

    public static void testAll() {
        System.out.println("=== Блок 1 (Завдання 1-8) ===");
        new Book("Кобзар", "Т. Шевченко", 1840, 250).printInfo();
        new Student("Олег", 20, 4.8).printStudent();
        BankAccount acc = new BankAccount("UA1001", "Іван", 1000); acc.deposit(500); acc.printAccount();
        new Point2D(3, 4).printPoint();
        new Product("Ноутбук", 25000, 2, "Електроніка").printProduct();
        Time t = new Time(23, 59, 59); t.tick(); System.out.println("Час: " + t.toUniversalString());
        System.out.println("Площа прямокутника: " + new Rectangle(5, 4).getArea());
        new Employee(1, "Петро", "Dev", 40000).printBadge();
    }
}