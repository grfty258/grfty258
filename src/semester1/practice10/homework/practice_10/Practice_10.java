package semester1.practice10.homework.practice_10;

import java.util.Arrays;
import java.util.Locale;

public class Practice_10 {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИЧНА РОБОТА №10: ПОЛІМОРФІЗМ ТА ІНТЕРФЕЙСИ ===\n");

        // --- БЛОК 1 (Завдання 1–8) ---
        PaymentInstrument[] payments = {
                new BankCardInstrument("Іван", 10000.0),
                new CryptoTokenInstrument("Олена", 45.0),
                new IbanDirectInstrument("Максим")
        };
        double totalPayments = 0.0;
        for (PaymentInstrument p : payments) {
            totalPayments += p.processPayment(10000.0);
        }
        System.out.println("1. Сумарні витрати на 3 платежі по 10000 грн: " + totalPayments);

        Shape2D[] shapes = {
                new CircleShape2D(3.0),
                new RectangleShape2D(4.0, 5.0),
                new EquilateralTriangleShape2D(6.0)
        };
        System.out.println("2. Фігура з найбільшою площею: " + findMaxAreaShape(shapes));

        System.out.println("3. Overloading: 1D=" + VectorMathOverload.norm(-5)
                + ", 2D=" + VectorMathOverload.norm(3, 4)
                + ", nD=" + VectorMathOverload.norm(new double[]{1, 2, 2}));
        BinaryOperation[] ops = {new AddOp(), new MultiplyOp(), new HypotenuseOp()};
        System.out.print("   Overriding для (3, 4): ");
        for (BinaryOperation op : ops) {
            System.out.print(op.apply(3.0, 4.0) + " ");
        }
        System.out.println();

        NotificationSender[] senders = {
                new EmailSender("user@ukr.net"),
                new SmsSender("+380991112233"),
                new TelegramBotSender("@student_dev")
        };
        System.out.println("4. Розсилка сповіщень:");
        broadcastAlert(senders, "Увага! Перевірка системи оповіщення на полігоні №10 розпочалася вчасно.");

        ShippingTariff[] tariffs = {new RoadTruckTariff(), new AirCargoTariff(), new RailFreightTariff()};
        double minCost = Double.MAX_VALUE;
        for (ShippingTariff t : tariffs) {
            double c = t.calculateCost(250.0, 600.0);
            if (c < minCost) minCost = c;
        }
        System.out.println("5. Найвигідніший тариф доставки (250 кг, 600 км): " + minCost + " грн");

        DifferentiableFunction[] funcs = {
                new QuadraticParabola(1.0, 2.0, 1.0),
                new NaturalLogFunction(3.0),
                new ExponentialGrowth(2.0, 0.5)
        };
        System.out.println("6. Похідні в точці x=2.0:");
        for (DifferentiableFunction fn : funcs) {
            System.out.printf(Locale.US, "   f(2)=%.3f, f'(2)=%.3f%n", fn.f(2.0), fn.derivativeAt(2.0));
        }

        UiWidget[] widgets = {
                new ButtonWidget("btn1", 120, 40, "Купити"),
                new TextInputWidget("inp1", 200, 35, "Введіть email"),
                new ProgressBarWidget("prg1", 300, 20, 75)
        };
        System.out.println("7. HTML сторінка:\n" + buildHtmlPage(widgets));

        IndustrialAsset[] assets = {
                new LinearDepreciationAsset("Верстат ЧПУ", 100000.0, 10),
                new DecliningBalanceAsset("Прес гідравлічний", 100000.0, 10, 0.2)
        };
        double totalBookValue = 0.0;
        for (IndustrialAsset a : assets) {
            totalBookValue += a.getBookValueAfterYears(3);
        }
        System.out.println("8. Залишкова вартість через 3 роки: " + totalBookValue);

        // --- БЛОК 2 (Завдання 9–16) ---
        Measurable[] measurables = {
                new BankVault(150.5),
                new HighwayRoute(480.0),
                new CpuCore(4.5)
        };
        System.out.println("9. Середнє значення Measurable[]: " + computeAverage(measurables));

        EnergyConvertible kinetic = new KineticBody(1000.0, 20.0);
        EnergyConvertible battery = new BatteryCell(500.0);
        System.out.printf(Locale.US, "10. Енергія: тіло=%.4f кВт*год, батарея=%.4f кВт*год%n",
                kinetic.getEnergyKwh(), battery.getEnergyKwh());

        AmphibiousRescueDrone drone = new AmphibiousRescueDrone(50.45, 30.52);
        System.out.println("11. Амфібійний дрон: " + testFlight(drone) + " | " + testDiving(drone) + " | " + logPosition(drone));

        DataValidator emailVal = new EmailValidator();
        DataValidator numVal = new PositiveNumberValidator();
        System.out.println("12. Валідація: email='" + emailVal.validateOrDefault("bad-email", "default@mail.com")
                + "', num='" + numVal.validateOrDefault("42.5", "0") + "', blankCheck=" + DataValidator.isNotNullOrBlank("ok"));

        EmergencyBeacon beacon = new EmergencyBeacon();
        System.out.println("13. Diamond Problem: " + beacon.emitAlert());

        EscrowSmartContract contract = new EscrowSmartContract("0xSECRET");
        System.out.println("14. SmartContract: verified=" + contract.verifySignature("0xSECRET")
                + ", executed=" + contract.executeContract(21000) + ", audit=" + contract.getAuditTrail());

        Transformable2D[] scene = {
                new BoundingBox(0, 0, 10, 20),
                new CircleRegion(5, 5, 4)
        };
        applyGlobalTransform(scene, 2.0, 3.0, 2.0);
        System.out.println("15. Трансформована сцена: " + Arrays.toString(scene));

        DataExportable[] exports = {
                new StudentGradeRecord("Андрій", 101, 4.85),
                new WeatherObservation("Київ", 18.5, 62)
        };
        System.out.println("16. Експорт даних:");
        for (DataExportable ex : exports) {
            System.out.println("   JSON: " + ex.toJson() + " | CSV: " + ex.toCsvRow());
        }

        // --- БЛОК 3 (Завдання 17–24) ---
        AbstractBird[] birds = {new Falcon(1.2), new EmperorPenguin(30.0)};
        FlyableUnit[] flyers = {new Falcon(1.1), new CargoPlane(850.0)};
        System.out.println("17. Птахи та літальні апарати: птахів=" + birds.length + ", літаючих=" + flyers.length);

        SmartLedChandelier lamp = new SmartLedChandelier("Вітальня", "Philips Hue");
        lamp.setBrightness(80);
        SmartUnderfloorHeating floor = new SmartUnderfloorHeating("Ванна", "Devi");
        floor.setTargetTemperature(26.0);
        AbstractSmartAppliance[] homeDevices = {lamp, floor};
        double totalWatts = 0.0;
        for (AbstractSmartAppliance dev : homeDevices) {
            totalWatts += dev.getCurrentWatts();
        }
        System.out.println("18. Енергоспоживання розумного будинку: " + totalWatts + " Вт");

        BlueChipStock apple = new BlueChipStock("AAPL", 10, 7500.0, 120.0);
        apple.buy(5);
        FixedTermDeposit deposit = new FixedTermDeposit("UAH-DEP", 50000.0, 0.14);
        System.out.println("19. Біржа: вартість акцій=" + apple.getMarketValueUah() + ", дивіденди=" + apple.calculateAnnualDividend()
                + ", відсотки депозиту=" + deposit.calculateAnnualDividend());

        Vec2D v = new Vec2D(1.0, 0.0);
        Rotation2DOperator rot = new Rotation2DOperator(Math.PI / 2.0);
        Vec2D rotated = rot.transform(v);
        Vec2D restored = rot.inverseTransform(rotated);
        System.out.println("20. Вектор: " + v + " -> поворот 90°: " + rotated + " -> назад: " + restored);

        ElectricCityBus bus = new ElectricCityBus("AA1111BB", 45, 320.0);
        DieselDumpTruck truck = new DieselDumpTruck("AA2222CC", 25.0);
        System.out.println("21. Автопарк: автобус місць=" + bus.getSeatCount() + ", самоскид тонн=" + truck.getMaxPayloadTons());

        PaladinCaptain paladin = new PaladinCaptain("Утер", 500);
        System.out.println("22. Паладин: постріл=" + paladin.fireShot() + ", лікування=" + paladin.healAlly());

        ElectronicScale scale = new ElectronicScale("LAB-01");
        scale.calibrate(100.0);
        System.out.println("23. Ваги самодіагностика: " + scale.runSelfCheck());

        TextProcessor[] pipeline = {new WhitespaceTrimmerProcessor(), new CaesarCipherProcessor(3)};
        String text = "  Hello Java  ";
        for (TextProcessor tp : pipeline) {
            text = tp.process(text);
        }
        System.out.println("24. Конвеєр тексту: " + text);

        // --- БЛОК 4 (Завдання 25–32) ---
        System.out.println("25. Pattern Matching instanceof:");
        for (Shape2D s : shapes) {
            if (s instanceof CircleShape2D c) {
                System.out.println("   Коло діаметром: " + c.getDiameter());
            } else if (s instanceof RectangleShape2D r) {
                System.out.println("   Прямокутник діагональ: " + r.getDiagonal() + ", квадрат: " + r.isSquare());
            }
        }
        Shape2D nullShape = null;
        System.out.println("   null instanceof Shape2D: " + (nullShape instanceof Shape2D));

        Object[] warehouse = {new Laptop(), new DesktopMonitor(), new ElectricScooter()};
        System.out.println("26. Заряджено пристроїв на складі: " + chargeAllPossible(warehouse));

        AbstractWorker[] staff = {
                new FullTimeDeveloper("Олег", 80000.0),
                new FopContractor("Марія", 70000.0),
                new InternStudent("Денис", 15000.0)
        };
        auditWorkers(staff);

        ShipModule[] modules = {
                new ShieldGenerator("Щит-1"),
                new WarpDrive("Варп-Ядро"),
                new LifeSupportModule("Кисень-А")
        };
        runShipInspection(modules);

        MediaItem[] media = {
                new VideoFile("Nature 4K", 4500.0, 2160, 600),
                new AudioFile("Symphony FLAC", 320.0, 1411),
                new EBookFile("Clean Code", 15.0, 464)
        };
        double hdMediaMb = 0.0;
        for (MediaItem m : media) {
            if (m instanceof VideoFile vf && vf.is4K()) hdMediaMb += vf.getSizeMb();
            if (m instanceof AudioFile af && af.isLossless()) hdMediaMb += af.getSizeMb();
        }
        System.out.println("29. Обсяг 4K відео та Lossless аудіо: " + hdMediaMb + " МБ");

        AbstractCustomer vip = new VipCustomer("Сергій");
        AbstractCustomer stud = new StudentCustomer("Аліна");
        System.out.println("30. Поліморфна знижка: VIP ціна=" + applyDiscount(1000.0, vip) + ", Студент=" + applyDiscount(1000.0, stud));

        Matrix2x2[] matrices = {
                new RotationMatrix2x2(Math.PI / 4.0),
                new SingularMatrix2x2(1, 2, 2, 4)
        };
        int invertibleCount = 0;
        for (Matrix2x2 mat : matrices) {
            if (mat instanceof InvertibleMatrix inv && inv.inverse() != null) {
                invertibleCount++;
            }
        }
        System.out.println("31. Кількість оборотних матриць: " + invertibleCount);

        CargoContainer[] containers = {
                new ChemicalContainer("C-101", 3),
                new FrozenFoodContainer("C-102", -18.0),
                new ElectronicsContainer("C-103")
        };
        inspectCustoms(containers);

        // --- БЛОК 5 (Завдання 33–40) ---
        double[] rawCoeffs = {1.1, 2.2};
        FinalCalibrationTable table = new FinalCalibrationTable("SN-9988", rawCoeffs);
        rawCoeffs[0] = 999.0;
        System.out.println("33. Захист final таблиці (g=" + FinalCalibrationTable.GRAVITY_G + "): " + table);

        AbstractSecurityProtocol jwt = new JwtSecurityProtocol();
        System.out.println("34. Шаблонний метод безпеки: " + jwt.runSecureCommand("valid-jwt", "DROP_CACHE"));

        MetricSpaceElement v1 = new ImmutableVector3D(0, 0, 0);
        MetricSpaceElement v2 = new ImmutableVector3D(3, 4, 0);
        System.out.println("35. Final клас через інтерфейс: відстань=" + v1.distanceTo(v2));

        PrintableDocument[] docs = {
                new FiscalReceipt("FN-2026-01", 1200.0),
                new WarehouseReport("Звіт за листопад")
        };
        System.out.println("36. Друк документів:");
        for (PrintableDocument d : docs) {
            System.out.println("   " + d.formatForPrinter());
        }

        PowerProducer[] grid = {
                new NuclearStation("АЕС-1", 1000.0),
                new SolarFarmStation("СЕС-Південь", 200.0),
                new HydroDamStation("ГЕС-Дніпро", 300.0)
        };
        System.out.println("37. Сумарна генерація енергомережі: " + SmartGridController.calculateTotalGridMw(grid, 0.75) + " МВт");

        CubicFunction cubic = new CubicFunction();
        System.out.printf(Locale.US, "38. Кубічна функція: інтеграл[0..3]=%.4f, корінь[2..3]=%.6f%n",
                cubic.integrateTrapezoid(0.0, 3.0, 1000),
                cubic.findRootBisection(2.0, 3.0, 1e-6));

        AbstractCombatUnit warrior = new TrollWarlord("Громмаш", 300, 40);
        AbstractCombatUnit paladinUnit = new RoyalPaladin("Артур", 350, 30);
        simulateRound(warrior, paladinUnit);

        System.out.println("40. Усі 40 завдань Практичної роботи №10 успішно виконано!");
    }

    // Допоміжні статичні методи для перевірки поліморфізму
    public static Shape2D findMaxAreaShape(Shape2D[] shapes) {
        Shape2D best = shapes[0];
        for (Shape2D s : shapes) {
            if (s.getArea() > best.getArea()) best = s;
        }
        return best;
    }

    public static void broadcastAlert(NotificationSender[] senders, String alertText) {
        for (NotificationSender s : senders) {
            System.out.println("   " + s.send(alertText));
        }
    }

    public static String buildHtmlPage(UiWidget[] pageElements) {
        StringBuilder sb = new StringBuilder("<div>\n");
        for (UiWidget w : pageElements) {
            sb.append("  ").append(w.renderHtml()).append("\n");
        }
        sb.append("</div>");
        return sb.toString();
    }

    public static double computeAverage(Measurable[] items) {
        double sum = 0.0;
        for (Measurable m : items) sum += m.getMeasure();
        return items.length == 0 ? 0.0 : sum / items.length;
    }

    public static String testFlight(Flyable f) {
        f.takeOff();
        return "висота=" + f.getMaxAltitude() + "м";
    }

    public static String testDiving(Swimmable s) {
        s.dive(30.0);
        return "глибина=" + s.getMaxDepth() + "м";
    }

    public static String logPosition(GpsTrackable g) {
        return "GPS=" + g.getCoordinates();
    }

    public static void applyGlobalTransform(Transformable2D[] objects, double dx, double dy, double scaleFactor) {
        for (Transformable2D obj : objects) {
            obj.translate(dx, dy);
            obj.scale(scaleFactor);
        }
    }

    public static int chargeAllPossible(Object[] items) {
        int count = 0;
        for (Object item : items) {
            if (item instanceof Rechargeable r) {
                r.chargeToFull();
                count++;
            }
        }
        return count;
    }

    public static void auditWorkers(AbstractWorker[] staff) {
        double baseFund = 0.0;
        double bonuses = 0.0;
        int insured = 0;
        for (AbstractWorker w : staff) {
            baseFund += w.getBaseSalary();
            if (w instanceof BonusEligible b) bonuses += b.calculateQuarterBonus();
            if (w instanceof MedicalInsured) insured++;
        }
        System.out.println("27. Аудит персоналу: фонд=" + baseFund + ", премії=" + bonuses + ", застраховано=" + insured);
    }

    public static void runShipInspection(ShipModule[] modules) {
        System.out.println("28. Інспекція модулів корабля:");
        for (ShipModule m : modules) {
            if (m instanceof ShieldGenerator sg) {
                sg.rechargeShields(500);
                System.out.println("   Щити заряджено: " + sg.getName());
            } else if (m instanceof WarpDrive wd) {
                System.out.println("   Варп-двигун стабільний: " + wd.checkAntimatterContainment());
            } else if (m instanceof LifeSupportModule lsm) {
                System.out.println("   Рівень кисню: " + lsm.getOxygenPercent() + "%");
            }
        }
    }

    public static double applyDiscount(double price, AbstractCustomer customer) {
        return price * (1.0 - customer.getDiscountPercent() / 100.0);
    }

    public static void inspectCustoms(CargoContainer[] containers) {
        int haz = 0;
        int ref = 0;
        for (CargoContainer c : containers) {
            if (c instanceof HazardousCargo) haz++;
            if (c instanceof RefrigeratedCargo) ref++;
        }
        System.out.println("32. Митниця: небезпечних=" + haz + ", рефрижераторів=" + ref);
    }

    public static void simulateRound(AbstractCombatUnit attacker, AbstractCombatUnit defender) {
        if (attacker instanceof SelfRegenerating reg) reg.regenerateHp();
        int dmg = attacker.calculateDamage();
        if (attacker instanceof CriticalStriker crit) dmg = (int) (dmg * crit.getCritMultiplier());
        if (defender instanceof ShieldBearer shield) dmg = shield.absorbDamage(dmg);
        defender.takeDamage(dmg);
        System.out.println("39. Раунд бою: " + attacker.getName() + " завдав " + dmg + " шкоди -> у "
                + defender.getName() + " лишилось " + defender.getHp() + " HP");
    }
}

// ==========================================
// БЛОК 1: КЛАСИ ДО ЗАВДАНЬ 1–8
// ==========================================

abstract class PaymentInstrument {
    private final String payerName;

    public PaymentInstrument(String payerName) {
        this.payerName = payerName;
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
    public BankCardInstrument(String payerName, double ignoredLimit) {
        super(payerName);
    }

    @Override
    public double calculateFee(double amount) {
        return amount * 0.015 + 5.0;
    }
}

class CryptoTokenInstrument extends PaymentInstrument {
    private final double gasFeeUah;

    public CryptoTokenInstrument(String payerName, double gasFeeUah) {
        super(payerName);
        this.gasFeeUah = gasFeeUah;
    }

    @Override
    public double calculateFee(double amount) {
        return gasFeeUah;
    }
}

class IbanDirectInstrument extends PaymentInstrument {
    public IbanDirectInstrument(String payerName) {
        super(payerName);
    }

    @Override
    public double calculateFee(double amount) {
        return amount <= 50000.0 ? 0.0 : amount * 0.005;
    }
}

abstract class Shape2D {
    public abstract double getArea();

    public abstract double getPerimeter();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s(S=%.2f, P=%.2f)", getClass().getSimpleName(), getArea(), getPerimeter());
    }
}

class CircleShape2D extends Shape2D {
    private final double radius;

    public CircleShape2D(double radius) {
        this.radius = radius;
    }

    public double getDiameter() {
        return 2.0 * radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2.0 * Math.PI * radius;
    }
}

class RectangleShape2D extends Shape2D {
    private final double width;
    private final double height;

    public RectangleShape2D(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getDiagonal() {
        return Math.hypot(width, height);
    }

    public boolean isSquare() {
        return Math.abs(width - height) < 1e-9;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2.0 * (width + height);
    }
}

class EquilateralTriangleShape2D extends Shape2D {
    private final double side;

    public EquilateralTriangleShape2D(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return (Math.sqrt(3.0) / 4.0) * side * side;
    }

    @Override
    public double getPerimeter() {
        return 3.0 * side;
    }
}

class VectorMathOverload {
    public static double norm(double x) {
        return Math.abs(x);
    }

    public static double norm(double x, double y) {
        return Math.hypot(x, y);
    }

    public static double norm(double[] v) {
        double sum = 0.0;
        for (double val : v) sum += val * val;
        return Math.sqrt(sum);
    }
}

abstract class BinaryOperation {
    public abstract double apply(double a, double b);
}

class AddOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) {
        return a + b;
    }
}

class MultiplyOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) {
        return a * b;
    }
}

class HypotenuseOp extends BinaryOperation {
    @Override
    public double apply(double a, double b) {
        return Math.hypot(a, b);
    }
}

abstract class NotificationSender {
    private final String recipient;

    public NotificationSender(String recipient) {
        this.recipient = recipient;
    }

    public String getRecipient() {
        return recipient;
    }

    public abstract String send(String message);
}

class EmailSender extends NotificationSender {
    public EmailSender(String recipient) {
        super(recipient);
    }

    @Override
    public String send(String message) {
        return "[Email -> " + getRecipient() + "] Тема: ALERT | " + message;
    }
}

class SmsSender extends NotificationSender {
    public SmsSender(String recipient) {
        super(recipient);
    }

    @Override
    public String send(String message) {
        String shortMsg = message.length() > 70 ? message.substring(0, 70) : message;
        return "[SMS -> " + getRecipient() + "] " + shortMsg;
    }
}

class TelegramBotSender extends NotificationSender {
    public TelegramBotSender(String recipient) {
        super(recipient);
    }

    @Override
    public String send(String message) {
        return "[TG -> " + getRecipient() + "] 🚨 **" + message + "**";
    }
}

abstract class ShippingTariff {
    public abstract double calculateCost(double weightKg, double distanceKm);
}

class RoadTruckTariff extends ShippingTariff {
    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return 15.0 * distanceKm + 2.5 * weightKg;
    }
}

class AirCargoTariff extends ShippingTariff {
    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return 45.0 * distanceKm + 18.0 * weightKg + 500.0;
    }
}

class RailFreightTariff extends ShippingTariff {
    @Override
    public double calculateCost(double weightKg, double distanceKm) {
        return 1200.0 + 4.0 * distanceKm + 0.8 * weightKg;
    }
}

abstract class DifferentiableFunction {
    public abstract double f(double x);

    public double derivativeAt(double x) {
        double h = 1e-5;
        return (f(x + h) - f(x - h)) / (2.0 * h);
    }
}

class QuadraticParabola extends DifferentiableFunction {
    private final double a, b, c;

    public QuadraticParabola(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double f(double x) {
        return a * x * x + b * x + c;
    }
}

class NaturalLogFunction extends DifferentiableFunction {
    private final double k;

    public NaturalLogFunction(double k) {
        this.k = k;
    }

    @Override
    public double f(double x) {
        return k * Math.log(x);
    }
}

class ExponentialGrowth extends DifferentiableFunction {
    private final double a, lambda;

    public ExponentialGrowth(double a, double lambda) {
        this.a = a;
        this.lambda = lambda;
    }

    @Override
    public double f(double x) {
        return a * Math.exp(lambda * x);
    }
}

abstract class UiWidget {
    protected String id;
    protected int width;
    protected int height;

    public UiWidget(String id, int width, int height) {
        this.id = id;
        this.width = width;
        this.height = height;
    }

    public abstract String renderHtml();
}

class ButtonWidget extends UiWidget {
    private final String label;

    public ButtonWidget(String id, int width, int height, String label) {
        super(id, width, height);
        this.label = label;
    }

    @Override
    public String renderHtml() {
        return "<button id=\"" + id + "\" style=\"width:" + width + "px;height:" + height + "px\">" + label + "</button>";
    }
}

class TextInputWidget extends UiWidget {
    private final String placeholder;

    public TextInputWidget(String id, int width, int height, String placeholder) {
        super(id, width, height);
        this.placeholder = placeholder;
    }

    @Override
    public String renderHtml() {
        return "<input id=\"" + id + "\" placeholder=\"" + placeholder + "\" />";
    }
}

class ProgressBarWidget extends UiWidget {
    private final int progressPercent;

    public ProgressBarWidget(String id, int width, int height, int progressPercent) {
        super(id, width, height);
        this.progressPercent = Math.max(0, Math.min(100, progressPercent));
    }

    @Override
    public String renderHtml() {
        return "<progress id=\"" + id + "\" value=\"" + progressPercent + "\" max=\"100\"></progress>";
    }
}

abstract class IndustrialAsset {
    private final String name;
    protected final double initialCost;
    protected final int usefulLifeYears;

    public IndustrialAsset(String name, double initialCost, int usefulLifeYears) {
        this.name = name;
        this.initialCost = initialCost;
        this.usefulLifeYears = usefulLifeYears;
    }

    public abstract double getBookValueAfterYears(int years);
}

class LinearDepreciationAsset extends IndustrialAsset {
    public LinearDepreciationAsset(String name, double initialCost, int usefulLifeYears) {
        super(name, initialCost, usefulLifeYears);
    }

    @Override
    public double getBookValueAfterYears(int years) {
        double factor = Math.max(0.0, 1.0 - ((double) years / usefulLifeYears));
        return initialCost * factor;
    }
}

class DecliningBalanceAsset extends IndustrialAsset {
    private final double rate;

    public DecliningBalanceAsset(String name, double initialCost, int usefulLifeYears, double rate) {
        super(name, initialCost, usefulLifeYears);
        this.rate = rate;
    }

    @Override
    public double getBookValueAfterYears(int years) {
        return initialCost * Math.pow(1.0 - rate, years);
    }
}

// ==========================================
// БЛОК 2: ІНТЕРФЕЙСИ ТА КЛАСИ ДО ЗАВДАНЬ 9–16
// ==========================================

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
    private final double frequencyGhz;

    public CpuCore(double frequencyGhz) {
        this.frequencyGhz = frequencyGhz;
    }

    @Override
    public double getMeasure() {
        return frequencyGhz;
    }
}

interface EnergyConvertible {
    double SPEED_OF_LIGHT = 299_792_458.0;
    double JOULES_PER_KWH = 3_600_000.0;

    double getEnergyJoules();

    default double getEnergyKwh() {
        return getEnergyJoules() / JOULES_PER_KWH;
    }
}

class KineticBody implements EnergyConvertible {
    private final double massKg;
    private final double velocityMs;

    public KineticBody(double massKg, double velocityMs) {
        this.massKg = massKg;
        this.velocityMs = velocityMs;
    }

    @Override
    public double getEnergyJoules() {
        return 0.5 * massKg * velocityMs * velocityMs;
    }
}

class BatteryCell implements EnergyConvertible {
    private final double wattHours;

    public BatteryCell(double wattHours) {
        this.wattHours = wattHours;
    }

    @Override
    public double getEnergyJoules() {
        return wattHours * 3600.0;
    }
}

interface Flyable {
    void takeOff();

    double getMaxAltitude();
}

interface Swimmable {
    void dive(double depthMeters);

    double getMaxDepth();
}

interface GpsTrackable {
    String getCoordinates();
}

class AmphibiousRescueDrone implements Flyable, Swimmable, GpsTrackable {
    private final double lat;
    private final double lon;

    public AmphibiousRescueDrone(double lat, double lon) {
        this.lat = lat;
        this.lon = lon;
    }

    @Override
    public void takeOff() {
    }

    @Override
    public double getMaxAltitude() {
        return 1500.0;
    }

    @Override
    public void dive(double depthMeters) {
    }

    @Override
    public double getMaxDepth() {
        return 50.0;
    }

    @Override
    public String getCoordinates() {
        return lat + ", " + lon;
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

class PositiveNumberValidator implements DataValidator {
    @Override
    public boolean isValid(String input) {
        if (!DataValidator.isNotNullOrBlank(input)) return false;
        try {
            return Double.parseDouble(input) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

interface AcousticSignal {
    default String emitAlert() {
        return "🔊 Звукова сирена 110 дБ";
    }
}

interface OpticalSignal {
    default String emitAlert() {
        return "🚨 Стробоскопічний маячок";
    }
}

class EmergencyBeacon implements AcousticSignal, OpticalSignal {
    @Override
    public String emitAlert() {
        return AcousticSignal.super.emitAlert() + " + " + OpticalSignal.super.emitAlert();
    }
}

interface Authenticatable {
    boolean verifySignature(String key);
}

interface Auditable {
    String getAuditTrail();
}

interface BlockchainSmartContract extends Authenticatable, Auditable {
    boolean executeContract(double gasLimit);
}

class EscrowSmartContract implements BlockchainSmartContract {
    private final String expectedKey;
    private String lastAudit = "INIT";

    public EscrowSmartContract(String expectedKey) {
        this.expectedKey = expectedKey;
    }

    @Override
    public boolean verifySignature(String key) {
        boolean ok = expectedKey.equals(key);
        lastAudit = "VERIFY:" + ok;
        return ok;
    }

    @Override
    public String getAuditTrail() {
        return lastAudit;
    }

    @Override
    public boolean executeContract(double gasLimit) {
        if (gasLimit >= 21000) {
            lastAudit += " -> EXECUTED";
            return true;
        }
        return false;
    }
}

interface Transformable2D {
    void translate(double dx, double dy);

    void scale(double factor);
}

class BoundingBox implements Transformable2D {
    private double x, y, w, h;

    public BoundingBox(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void scale(double factor) {
        w *= factor;
        h *= factor;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Box(%.1f, %.1f, %.1fx%.1f)", x, y, w, h);
    }
}

class CircleRegion implements Transformable2D {
    private double x, y, r;

    public CircleRegion(double x, double y, double r) {
        this.x = x;
        this.y = y;
        this.r = r;
    }

    @Override
    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void scale(double factor) {
        r *= factor;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Circle(%.1f, %.1f, r=%.1f)", x, y, r);
    }
}

interface DataExportable {
    String toJson();

    String toCsvRow();
}

class StudentGradeRecord implements DataExportable {
    private final String name;
    private final int group;
    private final double gpa;

    public StudentGradeRecord(String name, int group, double gpa) {
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }

    @Override
    public String toJson() {
        return String.format(Locale.US, "{\"name\":\"%s\",\"group\":%d,\"gpa\":%.2f}", name, group, gpa);
    }

    @Override
    public String toCsvRow() {
        return String.format(Locale.US, "%s,%d,%.2f", name, group, gpa);
    }
}

class WeatherObservation implements DataExportable {
    private final String city;
    private final double tempC;
    private final int humidity;

    public WeatherObservation(String city, double tempC, int humidity) {
        this.city = city;
        this.tempC = tempC;
        this.humidity = humidity;
    }

    @Override
    public String toJson() {
        return String.format(Locale.US, "{\"city\":\"%s\",\"tempC\":%.1f,\"humidity\":%d}", city, tempC, humidity);
    }

    @Override
    public String toCsvRow() {
        return String.format(Locale.US, "%s,%.1f,%d", city, tempC, humidity);
    }
}

// ==========================================
// БЛОК 3: ABSTRACT CLASS VS INTERFACE (17–24)
// ==========================================

abstract class AbstractBird {
    protected final String species;
    protected double weightKg;

    public AbstractBird(String species, double weightKg) {
        this.species = species;
        this.weightKg = weightKg;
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
    public Falcon(double weightKg) {
        super("Сокіл", weightKg);
    }

    @Override
    public String makeSound() {
        return "Кі-кі-кі!";
    }

    @Override
    public double getFlightSpeedKmh() {
        return 320.0;
    }
}

class EmperorPenguin extends AbstractBird implements SwimmingUnit {
    public EmperorPenguin(double weightKg) {
        super("Імператорський пінгвін", weightKg);
    }

    @Override
    public String makeSound() {
        return "Трубний крик";
    }

    @Override
    public double getDiveDepthMeters() {
        return 500.0;
    }
}

class CargoPlane implements FlyableUnit {
    private final double speedKmh;

    public CargoPlane(double speedKmh) {
        this.speedKmh = speedKmh;
    }

    @Override
    public double getFlightSpeedKmh() {
        return speedKmh;
    }
}

abstract class AbstractSmartAppliance {
    private final String room;
    private final String model;
    protected boolean poweredOn = true;

    public AbstractSmartAppliance(String room, String model) {
        this.room = room;
        this.model = model;
    }

    public abstract double getCurrentWatts();
}

interface Dimmable {
    void setBrightness(int percent);
}

interface HeatingCapable {
    void setTargetTemperature(double celsius);
}

class SmartLedChandelier extends AbstractSmartAppliance implements Dimmable {
    private int brightness = 100;

    public SmartLedChandelier(String room, String model) {
        super(room, model);
    }

    @Override
    public void setBrightness(int percent) {
        this.brightness = Math.max(0, Math.min(100, percent));
    }

    @Override
    public double getCurrentWatts() {
        return poweredOn ? 60.0 * (brightness / 100.0) : 0.0;
    }
}

class SmartUnderfloorHeating extends AbstractSmartAppliance implements HeatingCapable {
    private double targetTemp = 22.0;

    public SmartUnderfloorHeating(String room, String model) {
        super(room, model);
    }

    @Override
    public void setTargetTemperature(double celsius) {
        this.targetTemp = celsius;
    }

    @Override
    public double getCurrentWatts() {
        return poweredOn ? targetTemp * 40.0 : 0.0;
    }
}

abstract class AbstractFinancialInstrument {
    private final String ticker;
    protected int quantity;

    public AbstractFinancialInstrument(String ticker, int quantity) {
        this.ticker = ticker;
        this.quantity = quantity;
    }

    public abstract double getMarketValueUah();
}

interface Tradable {
    boolean buy(int qty);

    boolean sell(int qty);
}

interface DividendPaying {
    double calculateAnnualDividend();
}

class BlueChipStock extends AbstractFinancialInstrument implements Tradable, DividendPaying {
    private final double pricePerShare;
    private final double dividendPerShare;

    public BlueChipStock(String ticker, int quantity, double pricePerShare, double dividendPerShare) {
        super(ticker, quantity);
        this.pricePerShare = pricePerShare;
        this.dividendPerShare = dividendPerShare;
    }

    @Override
    public double getMarketValueUah() {
        return quantity * pricePerShare;
    }

    @Override
    public boolean buy(int qty) {
        if (qty <= 0) return false;
        quantity += qty;
        return true;
    }

    @Override
    public boolean sell(int qty) {
        if (qty <= 0 || qty > quantity) return false;
        quantity -= qty;
        return true;
    }

    @Override
    public double calculateAnnualDividend() {
        return quantity * dividendPerShare;
    }
}

class FixedTermDeposit extends AbstractFinancialInstrument implements DividendPaying {
    private final double principal;
    private final double annualRate;

    public FixedTermDeposit(String ticker, double principal, double annualRate) {
        super(ticker, 1);
        this.principal = principal;
        this.annualRate = annualRate;
    }

    @Override
    public double getMarketValueUah() {
        return principal;
    }

    @Override
    public double calculateAnnualDividend() {
        return principal * annualRate;
    }
}

class Vec2D {
    public final double x, y;

    public Vec2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "(%.2f, %.2f)", x, y);
    }
}

abstract class AbstractVectorOperator {
    private final String name;

    public AbstractVectorOperator(String name) {
        this.name = name;
    }

    public abstract Vec2D transform(Vec2D v);
}

interface InvertibleOperator {
    Vec2D inverseTransform(Vec2D v);
}

class Rotation2DOperator extends AbstractVectorOperator implements InvertibleOperator {
    private final double angleRad;

    public Rotation2DOperator(double angleRad) {
        super("Rotation");
        this.angleRad = angleRad;
    }

    @Override
    public Vec2D transform(Vec2D v) {
        return new Vec2D(
                v.x * Math.cos(angleRad) - v.y * Math.sin(angleRad),
                v.x * Math.sin(angleRad) + v.y * Math.cos(angleRad)
        );
    }

    @Override
    public Vec2D inverseTransform(Vec2D v) {
        double neg = -angleRad;
        return new Vec2D(
                v.x * Math.cos(neg) - v.y * Math.sin(neg),
                v.x * Math.sin(neg) + v.y * Math.cos(neg)
        );
    }
}

abstract class AbstractVehicle {
    private final String plateNumber;
    protected double mileageKm;

    public AbstractVehicle(String plateNumber) {
        this.plateNumber = plateNumber;
    }
}

interface CargoCarrier {
    double getMaxPayloadTons();
}

interface PassengerCarrier {
    int getSeatCount();
}

interface ElectricPowered {
    double getBatteryCapacityKwh();
}

class ElectricCityBus extends AbstractVehicle implements PassengerCarrier, ElectricPowered {
    private final int seats;
    private final double batteryKwh;

    public ElectricCityBus(String plateNumber, int seats, double batteryKwh) {
        super(plateNumber);
        this.seats = seats;
        this.batteryKwh = batteryKwh;
    }

    @Override
    public int getSeatCount() {
        return seats;
    }

    @Override
    public double getBatteryCapacityKwh() {
        return batteryKwh;
    }
}

class DieselDumpTruck extends AbstractVehicle implements CargoCarrier {
    private final double payloadTons;

    public DieselDumpTruck(String plateNumber, double payloadTons) {
        super(plateNumber);
        this.payloadTons = payloadTons;
    }

    @Override
    public double getMaxPayloadTons() {
        return payloadTons;
    }
}

abstract class AbstractMilitaryUnit {
    private final String unitName;
    protected int hp;

    public AbstractMilitaryUnit(String unitName, int hp) {
        this.unitName = unitName;
        this.hp = hp;
    }

    public abstract int getMoveSpeed();
}

interface RangedAttacker {
    int getAttackRange();

    int fireShot();
}

interface FieldHealer {
    int healAlly();
}

class PaladinCaptain extends AbstractMilitaryUnit implements RangedAttacker, FieldHealer {
    public PaladinCaptain(String unitName, int hp) {
        super(unitName, hp);
    }

    @Override
    public int getMoveSpeed() {
        return 6;
    }

    @Override
    public int getAttackRange() {
        return 15;
    }

    @Override
    public int fireShot() {
        return 45;
    }

    @Override
    public int healAlly() {
        return 60;
    }
}

abstract class AbstractLabDevice {
    private final String inventoryCode;

    public AbstractLabDevice(String inventoryCode) {
        this.inventoryCode = inventoryCode;
    }

    public abstract void performMeasurement();
}

interface Calibratable {
    void calibrate(double referenceValue);
}

interface SelfDiagnostic {
    boolean runSelfCheck();
}

class ElectronicScale extends AbstractLabDevice implements Calibratable, SelfDiagnostic {
    private boolean calibrated;

    public ElectronicScale(String inventoryCode) {
        super(inventoryCode);
    }

    @Override
    public void performMeasurement() {
    }

    @Override
    public void calibrate(double referenceValue) {
        calibrated = referenceValue > 0;
    }

    @Override
    public boolean runSelfCheck() {
        return calibrated;
    }
}

interface TextProcessor {
    String process(String text);
}

interface ReversibleProcessor extends TextProcessor {
    String reverseProcess(String text);
}

class CaesarCipherProcessor implements ReversibleProcessor {
    private final int shift;

    public CaesarCipherProcessor(int shift) {
        this.shift = shift;
    }

    @Override
    public String process(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) sb.append((char) (c + shift));
        return sb.toString();
    }

    @Override
    public String reverseProcess(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) sb.append((char) (c - shift));
        return sb.toString();
    }
}

class WhitespaceTrimmerProcessor implements TextProcessor {
    @Override
    public String process(String text) {
        return text.trim().replaceAll("\\s+", " ");
    }
}

// ==========================================
// БЛОК 4: INSTANCEOF ТА PATTERN MATCHING (25–32)
// ==========================================

interface Rechargeable {
    void chargeToFull();
}

class Laptop implements Rechargeable {
    @Override
    public void chargeToFull() {
    }
}

class ElectricScooter implements Rechargeable {
    @Override
    public void chargeToFull() {
    }
}

class DesktopMonitor {
}

abstract class AbstractWorker {
    private final String name;
    private final double baseSalary;

    public AbstractWorker(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}

interface BonusEligible {
    double calculateQuarterBonus();
}

interface MedicalInsured {
    double getInsuranceCoverage();
}

class FullTimeDeveloper extends AbstractWorker implements BonusEligible, MedicalInsured {
    public FullTimeDeveloper(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateQuarterBonus() {
        return getBaseSalary() * 0.25;
    }

    @Override
    public double getInsuranceCoverage() {
        return 100000.0;
    }
}

class FopContractor extends AbstractWorker implements BonusEligible {
    public FopContractor(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateQuarterBonus() {
        return 5000.0;
    }
}

class InternStudent extends AbstractWorker {
    public InternStudent(String name, double baseSalary) {
        super(name, baseSalary);
    }
}

abstract class ShipModule {
    private final String name;

    public ShipModule(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class ShieldGenerator extends ShipModule {
    public ShieldGenerator(String name) {
        super(name);
    }

    public void rechargeShields(int megajoules) {
    }
}

class WarpDrive extends ShipModule {
    public WarpDrive(String name) {
        super(name);
    }

    public boolean checkAntimatterContainment() {
        return true;
    }
}

class LifeSupportModule extends ShipModule {
    public LifeSupportModule(String name) {
        super(name);
    }

    public double getOxygenPercent() {
        return 98.7;
    }
}

abstract class MediaItem {
    private final String title;
    private final double sizeMb;

    public MediaItem(String title, double sizeMb) {
        this.title = title;
        this.sizeMb = sizeMb;
    }

    public double getSizeMb() {
        return sizeMb;
    }
}

class VideoFile extends MediaItem {
    private final int resolutionHeight;

    public VideoFile(String title, double sizeMb, int resolutionHeight, int durationSec) {
        super(title, sizeMb);
        this.resolutionHeight = resolutionHeight;
    }

    public boolean is4K() {
        return resolutionHeight >= 2160;
    }
}

class AudioFile extends MediaItem {
    private final int bitrateKbps;

    public AudioFile(String title, double sizeMb, int bitrateKbps) {
        super(title, sizeMb);
        this.bitrateKbps = bitrateKbps;
    }

    public boolean isLossless() {
        return bitrateKbps >= 1000;
    }
}

class EBookFile extends MediaItem {
    public EBookFile(String title, double sizeMb, int pageCount) {
        super(title, sizeMb);
    }
}

abstract class AbstractCustomer {
    private final String name;

    public AbstractCustomer(String name) {
        this.name = name;
    }

    public abstract double getDiscountPercent();
}

class VipCustomer extends AbstractCustomer {
    public VipCustomer(String name) {
        super(name);
    }

    @Override
    public double getDiscountPercent() {
        return 20.0;
    }
}

class StudentCustomer extends AbstractCustomer {
    public StudentCustomer(String name) {
        super(name);
    }

    @Override
    public double getDiscountPercent() {
        return 10.0;
    }
}

class Matrix2x2 {
    protected final double a11, a12, a21, a22;

    public Matrix2x2(double a11, double a12, double a21, double a22) {
        this.a11 = a11;
        this.a12 = a12;
        this.a21 = a21;
        this.a22 = a22;
    }

    public double determinant() {
        return a11 * a22 - a12 * a21;
    }
}

interface InvertibleMatrix {
    Matrix2x2 inverse();
}

class RotationMatrix2x2 extends Matrix2x2 implements InvertibleMatrix {
    public RotationMatrix2x2(double theta) {
        super(Math.cos(theta), -Math.sin(theta), Math.sin(theta), Math.cos(theta));
    }

    @Override
    public Matrix2x2 inverse() {
        double det = determinant();
        if (Math.abs(det) < 1e-9) return null;
        return new Matrix2x2(a22 / det, -a12 / det, -a21 / det, a11 / det);
    }
}

class SingularMatrix2x2 extends Matrix2x2 {
    public SingularMatrix2x2(double a11, double a12, double a21, double a22) {
        super(a11, a12, a21, a22);
    }
}

abstract class CargoContainer {
    private final String code;

    public CargoContainer(String code) {
        this.code = code;
    }
}

interface HazardousCargo {
    int getHazardClass();
}

interface RefrigeratedCargo {
    double getRequiredTempC();
}

class ChemicalContainer extends CargoContainer implements HazardousCargo {
    private final int hazardClass;

    public ChemicalContainer(String code, int hazardClass) {
        super(code);
        this.hazardClass = hazardClass;
    }

    @Override
    public int getHazardClass() {
        return hazardClass;
    }
}

class FrozenFoodContainer extends CargoContainer implements RefrigeratedCargo {
    private final double tempC;

    public FrozenFoodContainer(String code, double tempC) {
        super(code);
        this.tempC = tempC;
    }

    @Override
    public double getRequiredTempC() {
        return tempC;
    }
}

class ElectronicsContainer extends CargoContainer {
    public ElectronicsContainer(String code) {
        super(code);
    }
}

// ==========================================
// БЛОК 5: FINAL ТА СИНЕРГІЯ (33–40)
// ==========================================

class FinalCalibrationTable {
    public static final double GRAVITY_G = 9.80665;
    private final String sensorSerial;
    private final double[] coefficients;

    public FinalCalibrationTable(String sensorSerial, double[] coefficients) {
        this.sensorSerial = sensorSerial;
        this.coefficients = Arrays.copyOf(coefficients, coefficients.length);
    }

    @Override
    public String toString() {
        return sensorSerial + " -> " + Arrays.toString(coefficients);
    }
}

abstract class AbstractSecurityProtocol {
    protected abstract boolean authenticateUser(String token);

    protected abstract String executePayload(String command);

    public final String runSecureCommand(String token, String command) {
        if (token == null || !authenticateUser(token)) {
            return "403 FORBIDDEN";
        }
        return "[AUDITED] " + executePayload(command);
    }
}

class JwtSecurityProtocol extends AbstractSecurityProtocol {
    @Override
    protected boolean authenticateUser(String token) {
        return token.startsWith("valid-");
    }

    @Override
    protected String executePayload(String command) {
        return "Executed: " + command;
    }
}

interface MetricSpaceElement {
    double distanceTo(MetricSpaceElement other);

    double getNorm();
}

final class ImmutableVector3D implements MetricSpaceElement {
    private final double x, y, z;

    public ImmutableVector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public double getNorm() {
        return Math.sqrt(x * x + y * y + z * z);
    }

    @Override
    public double distanceTo(MetricSpaceElement other) {
        if (other instanceof ImmutableVector3D v) {
            return Math.sqrt(Math.pow(x - v.x, 2) + Math.pow(y - v.y, 2) + Math.pow(z - v.z, 2));
        }
        return Math.abs(this.getNorm() - other.getNorm());
    }
}

interface PrintableDocument {
    String formatForPrinter();
}

final class FiscalReceipt implements PrintableDocument {
    private final String fiscalNumber;
    private final double totalAmount;
    private final double vatAmount;

    public FiscalReceipt(String fiscalNumber, double totalAmount) {
        this.fiscalNumber = fiscalNumber;
        this.totalAmount = totalAmount;
        this.vatAmount = totalAmount * 0.20;
    }

    @Override
    public String formatForPrinter() {
        return String.format(Locale.US, "ЧЕК #%s: Разом=%.2f грн (ПДВ=%.2f грн)", fiscalNumber, totalAmount, vatAmount);
    }
}

class WarehouseReport implements PrintableDocument {
    private final String title;

    public WarehouseReport(String title) {
        this.title = title;
    }

    @Override
    public String formatForPrinter() {
        return "ЗВІТ СКЛАДУ: " + title;
    }
}

interface PowerProducer {
    double produceMw();
}

interface WeatherDependent {
    void updateWeatherCondition(double factor);
}

abstract class AbstractPowerStation implements PowerProducer {
    private final String stationId;

    public AbstractPowerStation(String stationId) {
        this.stationId = stationId;
    }

    public final double getNetOutputMw() {
        return produceMw() * 0.95;
    }
}

class NuclearStation extends AbstractPowerStation {
    private final double nominalMw;

    public NuclearStation(String stationId, double nominalMw) {
        super(stationId);
        this.nominalMw = nominalMw;
    }

    @Override
    public double produceMw() {
        return nominalMw;
    }
}

class SolarFarmStation extends AbstractPowerStation implements WeatherDependent {
    private final double maxMw;
    private double weatherFactor = 1.0;

    public SolarFarmStation(String stationId, double maxMw) {
        super(stationId);
        this.maxMw = maxMw;
    }

    @Override
    public void updateWeatherCondition(double factor) {
        this.weatherFactor = factor;
    }

    @Override
    public double produceMw() {
        return maxMw * weatherFactor;
    }
}

class HydroDamStation extends AbstractPowerStation implements WeatherDependent {
    private final double maxMw;
    private double waterFactor = 1.0;

    public HydroDamStation(String stationId, double maxMw) {
        super(stationId);
        this.maxMw = maxMw;
    }

    @Override
    public void updateWeatherCondition(double factor) {
        this.waterFactor = factor;
    }

    @Override
    public double produceMw() {
        return maxMw * waterFactor;
    }
}

class SmartGridController {
    public static double calculateTotalGridMw(PowerProducer[] stations, double weatherFactor) {
        double sum = 0.0;
        for (PowerProducer p : stations) {
            if (p instanceof WeatherDependent wd) {
                wd.updateWeatherCondition(weatherFactor);
            }
            if (p instanceof AbstractPowerStation aps) {
                sum += aps.getNetOutputMw();
            } else {
                sum += p.produceMw();
            }
        }
        return sum;
    }
}

interface Integrable1D {
    double evaluate(double x);

    default double integrateTrapezoid(double a, double b, int n) {
        double h = (b - a) / n;
        double sum = 0.5 * (evaluate(a) + evaluate(b));
        for (int i = 1; i < n; i++) {
            sum += evaluate(a + i * h);
        }
        return sum * h;
    }
}

interface RootFindable {
    double findRootBisection(double left, double right, double eps);
}

abstract class AbstractAnalyticFunction implements Integrable1D {
}

class CubicFunction extends AbstractAnalyticFunction implements RootFindable {
    @Override
    public double evaluate(double x) {
        return x * x * x - 2.0 * x - 5.0;
    }

    @Override
    public double findRootBisection(double left, double right, double eps) {
        double a = left;
        double b = right;
        while ((b - a) / 2.0 > eps) {
            double mid = (a + b) / 2.0;
            if (evaluate(mid) == 0.0) return mid;
            if (evaluate(a) * evaluate(mid) < 0) b = mid;
            else a = mid;
        }
        return (a + b) / 2.0;
    }
}

abstract class AbstractCombatUnit {
    private final String name;
    protected int hp;

    public AbstractCombatUnit(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public final boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int dmg) {
        hp = Math.max(0, hp - dmg);
    }

    public abstract int calculateDamage();
}

interface CriticalStriker {
    double getCritMultiplier();
}

interface SelfRegenerating {
    int regenerateHp();
}

interface ShieldBearer {
    int absorbDamage(int incoming);
}

class TrollWarlord extends AbstractCombatUnit implements CriticalStriker, SelfRegenerating {
    private final int baseDmg;

    public TrollWarlord(String name, int hp, int baseDmg) {
        super(name, hp);
        this.baseDmg = baseDmg;
    }

    @Override
    public int calculateDamage() {
        return baseDmg;
    }

    @Override
    public double getCritMultiplier() {
        return 1.5;
    }

    @Override
    public int regenerateHp() {
        hp += 15;
        return 15;
    }
}

class RoyalPaladin extends AbstractCombatUnit implements ShieldBearer, SelfRegenerating {
    private final int baseDmg;

    public RoyalPaladin(String name, int hp, int baseDmg) {
        super(name, hp);
        this.baseDmg = baseDmg;
    }

    @Override
    public int calculateDamage() {
        return baseDmg;
    }

    @Override
    public int absorbDamage(int incoming) {
        return (int) (incoming * 0.7);
    }

    @Override
    public int regenerateHp() {
        hp += 10;
        return 10;
    }
}