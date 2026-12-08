package semester1.practice10.homework;
import java.util.Arrays;

public class Practice10 {

    public static void main(String[] args) {
        System.out.println("ПРАКТИЧНА РОБОТА №10\n");

        System.out.println("--- Блок 1: Динамічний поліморфізм та масиви ---");
        PaymentInstrument[] payments = {
                new BankCardInstrument("Іван Петренко", 1.5, 5.0),
                new CryptoTokenInstrument("Олена Коваль", 40.0),
                new IbanDirectInstrument("Максим Сидоренко")
        };

        double amount = 10000.0;
        for (PaymentInstrument p : payments) {
            System.out.printf("%s: сумарні витрати = %.2f грн (комісія: %.2f грн)%n",
                    p.getPayerName(), p.processPayment(amount), p.calculateFee(amount));
        }

        System.out.println("\n--- Блок 2: Інтерфейси та дефолтні методи ---");
        Measurable[] items = {
                new BankVault(1500.0),
                new HighwayRoute(240.5),
                new CpuCore(3.8)
        };
        System.out.printf("Середнє значення показників: %.2f%n", computeAverage(items));

        EmailValidator emailVal = new EmailValidator();
        System.out.println("Перевірка пошти: " + emailVal.validateOrDefault("test@domain.com", "default@domain.com"));
        System.out.println("Перевірка некоректної пошти: " + emailVal.validateOrDefault("invalid-email", "default@domain.com"));

        System.out.println("\n--- Блок 3: Абстрактні класи та інтерфейси ---");
        AbstractBird[] birds = {
                new Falcon("Сокіл сапсан", 0.8, 320.0),
                new EmperorPenguin("Імператорський пінгвін", 30.0, 50.0)
        };

        for (AbstractBird bird : birds) {
            System.out.println(bird.getSpecies() + " каже: " + bird.makeSound());
            if (bird instanceof FlyableUnit f) {
                System.out.printf("  -> Швидкість польоту: %.1f км/год%n", f.getFlightSpeedKmh());
            }
            if (bird instanceof SwimmingUnit s) {
                System.out.printf("  -> Глибина занурення: %.1f м%n", s.getDiveDepthMeters());
            }
        }

        System.out.println("\n--- Блок 4: Перевірка типів через instanceof ---");
        Shape2D[] shapes = {
                new CircleShape(5.0),
                new RectangleShape(4.0, 6.0),
                new RectangleShape(5.0, 5.0)
        };

        for (Shape2D s : shapes) {
            if (s instanceof CircleShape c) {
                System.out.printf("Коло з діаметром: %.2f (S = %.2f)%n", c.getDiameter(), c.getArea());
            } else if (s instanceof RectangleShape r) {
                System.out.printf("Прямокутник (діагональ: %.2f, квадрат: %s)%n",
                        r.getDiagonal(), r.isSquare() ? "так" : "ні");
            }
        }

        System.out.println("\n--- Блок 5: Ключове слово final та безпека ---");
        AbstractSecurityProtocol protocol = new JwtSecurityProtocol();
        System.out.println("Результат з вірним токеном: " + protocol.runSecureCommand("valid-token", "GET_DATA"));
        System.out.println("Результат з невірним токеном: " + protocol.runSecureCommand("wrong-token", "GET_DATA"));

        FinalCalibrationTable table = new FinalCalibrationTable("SN-9942", new double[]{1.0, 2.5, 4.0});
        System.out.println(table);
    }

    public static double computeAverage(Measurable[] items) {
        if (items == null || items.length == 0) return 0.0;
        double sum = 0.0;
        for (Measurable m : items) {
            sum += m.getMeasure();
        }
        return sum / items.length;
    }
}

abstract class PaymentInstrument {
    private final String payerName;

    public PaymentInstrument(String payerName) {
        this.payerName = (payerName == null || payerName.isBlank()) ? "Невідомий" : payerName;
    }

    public String getPayerName() {
        return payerName;
    }

    public abstract double calculateFee(double amount);

    public double processPayment(double amount) {
        return amount + calculateFee(amount);
    }
}

class BankCardInstrument extends PaymentInstrument {
    private final double percentFee;
    private final double fixedFee;

    public BankCardInstrument(String payerName, double percentFee, double fixedFee) {
        super(payerName);
        this.percentFee = percentFee;
        this.fixedFee = fixedFee;
    }

    @Override
    public double calculateFee(double amount) {
        return amount * (percentFee / 100.0) + fixedFee;
    }
}

class CryptoTokenInstrument extends PaymentInstrument {
    private final double networkFeeUah;

    public CryptoTokenInstrument(String payerName, double networkFeeUah) {
        super(payerName);
        this.networkFeeUah = networkFeeUah;
    }

    @Override
    public double calculateFee(double amount) {
        return networkFeeUah;
    }
}

class IbanDirectInstrument extends PaymentInstrument {

    public IbanDirectInstrument(String payerName) {
        super(payerName);
    }

    @Override
    public double calculateFee(double amount) {
        if (amount <= 50000.0) {
            return 0.0;
        }
        return amount * 0.005;
    }
}

interface Measurable {
    double getMeasure();
}

class BankVault implements Measurable {
    private final double goldKg;

    public BankVault(double goldKg) {
        this.goldKg = goldKg;
    }

    @Override
    public double getMeasure() {
        return goldKg;
    }
}

class HighwayRoute implements Measurable {
    private final double lengthKm;

    public HighwayRoute(double lengthKm) {
        this.lengthKm = lengthKm;
    }

    @Override
    public double getMeasure() {
        return lengthKm;
    }
}

class CpuCore implements Measurable {
    private final double clockGhz;

    public CpuCore(double clockGhz) {
        this.clockGhz = clockGhz;
    }

    @Override
    public double getMeasure() {
        return clockGhz;
    }
}

interface DataValidator {
    boolean isValid(String input);

    default String validateOrDefault(String input, String fallback) {
        return isValid(input) ? input : fallback;
    }

    static boolean isNotNullOrBlank(String s) {
        return s != null && !s.isBlank();
    }
}

class EmailValidator implements DataValidator {
    @Override
    public boolean isValid(String input) {
        return DataValidator.isNotNullOrBlank(input) && input.contains("@") && input.contains(".");
    }
}

abstract class AbstractBird {
    private final String species;
    private final double weightKg;

    public AbstractBird(String species, double weightKg) {
        this.species = species;
        this.weightKg = weightKg;
    }

    public String getSpecies() {
        return species;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public abstract String makeSound();
}

interface FlyableUnit {
    double getFlightSpeedKmh();
}

interface SwimmingUnit {
    double getDiveDepthMeters();
}

class Falcon extends AbstractBird implements FlyableUnit {
    private final double topSpeed;

    public Falcon(String species, double weightKg, double topSpeed) {
        super(species, weightKg);
        this.topSpeed = topSpeed;
    }

    @Override
    public String makeSound() {
        return "Крик сокола!";
    }

    @Override
    public double getFlightSpeedKmh() {
        return topSpeed;
    }
}

class EmperorPenguin extends AbstractBird implements SwimmingUnit {
    private final double maxDepth;

    public EmperorPenguin(String species, double weightKg, double maxDepth) {
        super(species, weightKg);
        this.maxDepth = maxDepth;
    }

    @Override
    public String makeSound() {
        return "Крик пінгвіна!";
    }

    @Override
    public double getDiveDepthMeters() {
        return maxDepth;
    }
}

abstract class Shape2D {
    public abstract double getArea();
    public abstract double getPerimeter();
}

class CircleShape extends Shape2D {
    private final double radius;

    public CircleShape(double radius) {
        this.radius = Math.max(0.1, radius);
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public double getDiameter() {
        return radius * 2;
    }
}

class RectangleShape extends Shape2D {
    private final double width;
    private final double height;

    public RectangleShape(double width, double height) {
        this.width = Math.max(0.1, width);
        this.height = Math.max(0.1, height);
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    public double getDiagonal() {
        return Math.sqrt(width * width + height * height);
    }

    public boolean isSquare() {
        return Math.abs(width - height) < 1e-9;
    }
}

abstract class AbstractSecurityProtocol {

    protected abstract boolean authenticateUser(String token);

    protected abstract String executePayload(String command);

    public final String runSecureCommand(String token, String command) {
        if (!authenticateUser(token)) {
            return "403 СКАСОВАНО";
        }
        return "[ПЕРЕВІРЕНО] " + executePayload(command);
    }
}

class JwtSecurityProtocol extends AbstractSecurityProtocol {

    @Override
    protected boolean authenticateUser(String token) {
        return "valid-token".equals(token);
    }

    @Override
    protected String executePayload(String command) {
        return "Виконано команду: " + command;
    }
}

class FinalCalibrationTable {
    public static final double GRAVITY_G = 9.80665;
    private final String sensorSerial;
    private final double[] coefficients;

    public FinalCalibrationTable(String sensorSerial, double[] coefficients) {
        this.sensorSerial = sensorSerial;
        if (coefficients == null) {
            this.coefficients = new double[0];
        } else {
            this.coefficients = Arrays.copyOf(coefficients, coefficients.length);
        }
    }

    public double[] getCoefficients() {
        return Arrays.copyOf(coefficients, coefficients.length);
    }

    @Override
    public String toString() {
        return String.format("Калібрувальна таблиця [%s], G=%.5f, коефіцієнти=%s",
                sensorSerial, GRAVITY_G, Arrays.toString(coefficients));
    }
}