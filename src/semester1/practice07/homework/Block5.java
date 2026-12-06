package semester1.practice07.homework;

public class Block5 {

    public static class Point {
        private double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
        public double getX() { return x; } public double getY() { return y; }
    }

    public static class LineSegment {
        private Point p1, p2;
        public LineSegment(Point p1, Point p2) { this.p1 = p1; this.p2 = p2; }
        public double getLength() {
            double dx = p2.getX() - p1.getX(), dy = p2.getY() - p1.getY();
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    public static class ClientAccount {
        private String owner;
        private double balance;
        public ClientAccount(String owner, double balance) { this.owner = owner; this.balance = balance; }
        public void transfer(ClientAccount target, double amount) {
            if (this.balance >= amount && amount > 0) {
                this.balance -= amount;
                target.balance += amount;
            }
        }
    }

    public static class Engine {
        private int hp;
        public Engine(int hp) { this.hp = hp; }
        public void start() { System.out.println("Двигун (" + hp + " к.с.) заведено!"); }
    }

    public static class CarWithEngine {
        private Engine engine;
        public CarWithEngine(Engine engine) { this.engine = engine; }
        public void start() { engine.start(); }
    }

    public static class Hero {
        private String name;
        private int hp, attack;
        public Hero(String name, int hp, int attack) { this.name = name; this.hp = hp; this.attack = attack; }
        public void hit(Hero target) { target.hp -= this.attack; }
    }

    public static class Vector3D {
        private double x, y, z;
        public Vector3D(double x, double y, double z) { this.x = x; this.y = y; this.z = z; }
        public boolean isOrthogonal(Vector3D o) { return (this.x * o.x + this.y * o.y + this.z * o.z) == 0; }
    }

    public static void testAll() {
        System.out.println("=== Блок 5 (Завдання 33-40) ===");
        LineSegment seg = new LineSegment(new Point(0, 0), new Point(3, 4));
        System.out.println("Довжина відрізка: " + seg.getLength());

        CarWithEngine car = new CarWithEngine(new Engine(300));
        car.start();

        Vector3D v1 = new Vector3D(1, 0, 0);
        Vector3D v2 = new Vector3D(0, 1, 0);
        System.out.println("Вектори ортогональні: " + v1.isOrthogonal(v2));
    }
}