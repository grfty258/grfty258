package semester1.practice07.homework;

public class Block2 {

    public static class User {
        private String login, email, role;
        private boolean isActive;

        public User(String login, String email, String role, boolean isActive) {
            this.login = login;
            this.email = email;
            this.role = role;
            this.isActive = isActive;
        }
        public User(String login, String email) { this(login, email, "USER", true); }
        public User(String login) { this(login, login + "@domain.com"); }
        public User() { this("guest"); }

        public void printProfile() {
            System.out.println("User: " + login + " (" + role + ")");
        }
    }

    public static class Fraction {
        private int numerator, denominator;

        public Fraction(int numerator, int denominator) {
            this.numerator = denominator < 0 ? -numerator : numerator;
            this.denominator = denominator == 0 ? 1 : Math.abs(denominator);
        }
        public Fraction(int wholeNumber) { this(wholeNumber, 1); }
        public Fraction() { this(0, 1); }

        public void print() {
            System.out.println(numerator + "/" + denominator);
        }
    }

    public static class Car {
        private String brand, model;
        private int year;
        private double mileage;
        private boolean engineStarted;

        public Car(String brand, String model, int year, double mileage) {
            this.brand = brand;
            this.model = model;
            this.year = year;
            this.mileage = mileage;
        }
        public Car(String brand, String model, int year) { this(brand, model, year, 0.0); }
        public Car() { this("Unknown", "Standard", 2024); }

        public void startEngine() {
            this.engineStarted = true;
            System.out.println("Двигун " + brand + " запущено.");
        }

        public void drive(double km) {
            if (engineStarted) mileage += km;
            else System.out.println("Заведіть двигун!");
        }
    }

    public static class SmartBulb {
        private int brightness, colorTemp;
        private boolean isOn;

        public SmartBulb(int brightness, int colorTemp, boolean isOn) {
            this.brightness = Math.max(0, Math.min(100, brightness));
            this.colorTemp = Math.max(2700, Math.min(6500, colorTemp));
            this.isOn = isOn;
        }
        public SmartBulb(int brightness) { this(brightness, 4000, true); }
        public SmartBulb() { this(50); }

        public void printStatus() {
            System.out.println("SmartBulb [стан=" + (isOn ? "УВІМК" : "ВИМК") + ", яскравість=" + brightness + "%, температура=" + colorTemp + "K]");
        }
    }

    public static class QueryBuilder {
        private String table, fields = "*", whereClause = "";

        public QueryBuilder(String table) { this.table = table; }
        public QueryBuilder select(String fields) { this.fields = fields; return this; }
        public QueryBuilder where(String condition) { this.whereClause = condition; return this; }

        public String build() {
            return "SELECT " + fields + " FROM " + table + (whereClause.isEmpty() ? "" : " WHERE " + whereClause) + ";";
        }
    }

    public static class CoffeeOrder {
        private String type, size;
        private int sugarCount;
        private boolean withSyrup;
        private double finalPrice;

        public CoffeeOrder(String type, String size, int sugarCount, boolean withSyrup) {
            this.type = type;
            this.size = size;
            this.sugarCount = sugarCount;
            this.withSyrup = withSyrup;
            this.finalPrice = (type.equals("Капучино") ? 55 : 40) * (size.equals("Large") ? 1.6 : 1.3) + (withSyrup ? 15 : 0);
        }
        public CoffeeOrder(String type, String size) { this(type, size, 0, false); }
        public CoffeeOrder(String type) { this(type, "Medium"); }

        public void printReceipt() {
            System.out.println("Кава: " + type + " (" + size + ") | До сплати: " + finalPrice + " грн");
        }
    }

    public static class Box {
        private double w, h, d;
        private String material;

        public Box(double w, double h, double d, String material) {
            this.w = w; this.h = h; this.d = d; this.material = material;
        }
        public Box(double size, String material) { this(size, size, size, material); }
        public Box(Box other) { this(other.w, other.h, other.d, other.material); }

        public double getVolume() { return w * h * d; }
    }

    public static class FlightTicket {
        private String ticketNumber, passengerName, flightNumber, departureCity, arrivalCity, seatNumber;
        private boolean hasBaggage;

        public FlightTicket(String tNum, String pName, String fNum, String dep, String arr, String seat, boolean bag) {
            this.ticketNumber = tNum;
            this.passengerName = pName;
            this.flightNumber = fNum;
            this.departureCity = dep;
            this.arrivalCity = arr;
            this.seatNumber = seat;
            this.hasBaggage = bag;
        }
        public FlightTicket(String tNum, String pName, String fNum, String dep, String arr) {
            this(tNum, pName, fNum, dep, arr, "UNASSIGNED", false);
        }

        public void assignSeat(String seat) { this.seatNumber = seat; }
    }

    public static void testAll() {
        System.out.println("=== Блок 2 (Завдання 9-16) ===");
        new User("admin").printProfile();
        new Fraction(3, 4).print();
        Car c = new Car("Toyota", "Camry", 2021);
        c.startEngine();
        c.drive(50);
        new SmartBulb().printStatus();
        System.out.println("SQL: " + new QueryBuilder("users").select("name").where("id = 1").build());
        new CoffeeOrder("Еспресо", "Small").printReceipt();
        System.out.println("Об'єм коробки: " + new Box(5, "Картон").getVolume());
        new FlightTicket("TK12", "Іван", "PS1", "Київ", "Лондон").assignSeat("14B");
    }
}