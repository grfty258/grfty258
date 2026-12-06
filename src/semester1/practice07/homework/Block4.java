package semester1.practice07.homework;

public class Block4 {

    public static class UserAccount {
        private int id;
        private String username;
        private static int nextId = 1001;
        public UserAccount(String username, String email) {
            this.id = nextId++;
            this.username = username;
        }
        public int getId() { return id; }
    }

    public static class ServerConfig {
        public static final String SERVER_NAME = "EnterpriseServer";
        public static final int MAX_CONNECTIONS = 5;
        private static int active = 0;
        public static boolean connect() { if (active < MAX_CONNECTIONS) { active++; return true; } return false; }
    }

    public static class MathUtils {
        private MathUtils() {}
        public static long factorial(int n) {
            long res = 1;
            for (int i = 1; i <= n; i++) res *= i;
            return res;
        }
        public static int clamp(int val, int min, int max) { return Math.max(min, Math.min(max, val)); }
    }

    public static class CurrencyExchange {
        private static double usdRate = 41.5;
        public static double usdToUah(double usd) { return usd * usdRate; }
    }

    public static class FleetCar {
        private static int totalCars = 0;
        public FleetCar() { totalCars++; }
        public static int getTotalCars() { return totalCars; }
    }

    public static class StringUtils {
        private StringUtils() {}
        public static boolean isPalindrome(String s) {
            String clean = s.replaceAll("\\s+", "").toLowerCase();
            return clean.equals(new StringBuilder(clean).reverse().toString());
        }
    }

    public static class GameSession {
        private static int count = 0;
        public static final int MAX = 3;
        private GameSession() { count++; }
        public static GameSession create() { return count < MAX ? new GameSession() : null; }
    }

    public static class PhysicsEngine {
        public static final double G = 9.80665;
        public static double freeFallDistance(double t) { return (G * t * t) / 2; }
    }

    public static void testAll() {
        System.out.println("=== Блок 4 (Завдання 25-32) ===");
        System.out.println("Новий ID: " + new UserAccount("alex", "a@mail.com").getId());
        System.out.println("Факторіал 4: " + MathUtils.factorial(4));
        System.out.println("Паліндром 'radar': " + StringUtils.isPalindrome("radar"));
        System.out.println("Вільне падіння за 2с: " + PhysicsEngine.freeFallDistance(2) + " м");
    }
}