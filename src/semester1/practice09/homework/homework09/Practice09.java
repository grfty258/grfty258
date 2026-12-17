package semester1.practice09.homework.homework09;

import java.util.Arrays;
import java.util.Locale;

public class Practice09 {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИЧНА РОБОТА №9 ===\n");

        ImmutableGeoPoint p1 = new ImmutableGeoPoint(50.4501, 30.5234);
        ImmutableGeoPoint p2 = p1.shift(0.5, -1.2);
        System.out.println("1. Координати: " + p1 + " -> зміщена: " + p2);

        double[] rawSamples = {10.5, 20.0, 30.5};
        LabMeasurement measurement = new LabMeasurement("Тест-1", rawSamples);
        rawSamples[0] = 999.0;
        double[] readBack = measurement.getSamples();
        readBack[1] = -999.0;
        System.out.println("2. Захисне копіювання масиву: " + measurement);

        CryptoVault vault = new CryptoVault("bc1qxy2kgdygjrsqtzq2n0yrf2493p83kkfjhx0wlh", "apple banana cherry", 2.5);
        vault.unlock("apple banana cherry");
        System.out.println("3. Переказ BTC: " + vault.sendBtc(0.75, "bc1qtarget") + " | " + vault);

        ClosedInterval interval = new ClosedInterval(10.0, 2.0);
        System.out.println("4. Інтервал: " + interval + ", перетин з [4; 8]: " + interval.overlaps(new ClosedInterval(4.0, 8.0)));

        RgbColor c1 = new RgbColor(120, 200, 300);
        RgbColor c2 = c1.invert().mixWith(new RgbColor(50, 50, 50));
        System.out.println("5. Кольори: " + c1 + " (" + c1.toHex() + "), мікс: " + c2 + " (" + c2.toHex() + ")");

        HighSecuritySafe safe = new HighSecuritySafe(1234, 5000.0);
        safe.takeCash(1111, 500.0);
        safe.takeCash(1111, 500.0);
        safe.takeCash(1111, 500.0);
        System.out.println("6. Сейф після 3 невдалих спроб: зняття 100 -> " + safe.takeCash(1234, 100.0) + ", баланс: " + safe.getCash());

        EncapsulatedPolynomial poly = new EncapsulatedPolynomial(new double[]{2.0, 3.0, 1.0});
        System.out.println("7. Многочлен: " + poly + ", P(2) = " + poly.evaluate(2.0));

        MedicalRecord record = new MedicalRecord("PAT-01", "Іван Коваленко", 2, true, new String[]{"Пил", "Арахіс"});
        System.out.println("8. Медкартка: " + record + ", алергія на пил: " + record.hasAllergyTo("пил"));

        CompositeCircle circle = new CompositeCircle(0.0, 0.0, 5.0);
        System.out.println("9. Коло: " + circle + ", точка (3, 4) всередині: " + circle.containsPoint(new Point2D(3.0, 4.0)));

        Automobile auto = new Automobile("Toyota Corolla", "Petrol", 1600);
        auto.accelerate(40.0);
        auto.startEngine();
        auto.accelerate(60.0);
        System.out.println("10. Авто: " + auto);

        SmartDevice phone = new SmartDevice("PhoneX", 4000, 80, 6.5, 85);
        phone.watchVideo(25);
        System.out.println("11. Смартфон: " + phone);

        Point2D sPt = new Point2D(0.0, 0.0);
        Point2D ePt = new Point2D(6.0, 8.0);
        LineSegment seg = new LineSegment(sPt, ePt);
        sPt.setLocation(100.0, 100.0);
        System.out.println("12. Відрізок: " + seg + ", довжина: " + seg.getLength() + ", середина: " + seg.getMidpoint());

        BankAccount familyAcc = new BankAccount("UA123456", 1000.0);
        PlasticCard card1 = new PlasticCard("4149-1111", "12/28", familyAcc);
        PlasticCard card2 = new PlasticCard("4149-2222", "12/28", familyAcc);
        card1.payAtTerminal(300.0);
        card2.payAtTerminal(200.0);
        System.out.println("13. Сімейний рахунок після двох карток: " + familyAcc.getBalance());

        HeroCharacter hero = new HeroCharacter("Артур", 20);
        hero.equip(new WeaponItem("Меч Світла", 15, 25));
        System.out.println("14. Герой удар 1: " + hero.attack() + ", удар 2: " + hero.attack() + ", удар 3: " + hero.attack());

        ParcelOrder order = new ParcelOrder("ORD-101", 2.5, new DeliveryAddress("Київ", "Хрещатик", 12));
        order.changeDestination(new DeliveryAddress("Львів", "Довженка", 5));
        order.markAsShipped();
        order.changeDestination(new DeliveryAddress("Одеса", "Дерибасівська", 1));
        System.out.println("15. Замовлення: " + order);

        TemperatureSensor sensor = new TemperatureSensor(18.5);
        HeatingUnit heater = new HeatingUnit(2.0);
        ClimateController climate = new ClimateController(sensor, heater, 21.0);
        climate.regulate();
        System.out.println("16. Клімат-контроль: " + climate);

        Polyline polyline = new Polyline(10);
        polyline.addVertex(0.0, 0.0);
        polyline.addVertex(3.0, 0.0);
        polyline.addVertex(3.0, 4.0);
        System.out.println("17. Ламана: довжина = " + polyline.getTotalLength() + ", замкнений периметр = " + polyline.getClosedPerimeter());

        ShoppingOrder cart = new ShoppingOrder(10);
        cart.addItem("Мишка", 500.0, 1);
        cart.addItem("Мишка", 500.0, 1);
        cart.addItem("Клавіатура", 1200.0, 1);
        System.out.println("18. Кошик:\n" + cart);

        Bookshelf shelf = new Bookshelf("Фантастика", 5);
        shelf.putBook(new BookItem("Дюна", "Ф. Герберт", 688));
        shelf.putBook(new BookItem("Соляріс", "С. Лем", 256));
        System.out.println("19. Полиця: сторінок = " + shelf.getTotalPagesOnShelf() + ", найдовша книга = " + shelf.findLongestBook());

        Playlist playlist = new Playlist("Дорога", 5);
        playlist.addTrack(new AudioTrack("Track One", "Artist A", 185));
        playlist.addTrack(new AudioTrack("Track Two", "Artist B", 215));
        System.out.println("20. Плейлист:\n" + playlist);

        DataCenterCluster cluster = new DataCenterCluster("EU-Central", 3);
        cluster.addNode(new ServerNode("10.0.0.1", 64, 20, true));
        cluster.addNode(new ServerNode("10.0.0.2", 32, 30, true));
        System.out.println("21. Кластер: розгортання 32 ГБ -> " + cluster.deployContainer(32));

        UniversityCourse course = new UniversityCourse("ООП на Java", 4);
        course.addModule(new CourseModule("Інкапсуляція та композиція", 15, 30, 50.0));
        course.addModule(new CourseModule("Абстракція та поліморфізм", 15, 30, 50.0));
        System.out.println("22. Курс: кредитів = " + course.getEctsCredits() + ", сума балів 100: " + course.isMaxScoreExact100());

        PassengerTrain train = new PassengerTrain("Київ - Харків", 4);
        TrainCarriage c10 = new TrainCarriage(1, "Купе", 36, 10);
        train.attachCarriage(c10);
        train.bookTicketsInCarriage(1, 5);
        System.out.println("23. Потяг: вільних місць = " + train.getTotalFreeSeats());

        EquationSystem system = new EquationSystem(4);
        system.addEquation(new LinearEquation(1.0, 1.0, 5.0));
        system.addEquation(new LinearEquation(2.0, -1.0, 1.0));
        System.out.println("24. Система рівнянь для (2, 3): " + system.checkSolution(2.0, 3.0));

        AbstractShape shapeCircle = new CircleShape("Синій", 3.0);
        AbstractShape shapeRect = new RectangleShape("Зелений", 4.0, 5.0);
        System.out.println("25. Фігури: " + shapeCircle + " | " + shapeRect);

        AbstractPowerPlant solar = new SolarPowerPlant("СЕС-1", 10.0, 0.8);
        AbstractPowerPlant wind = new WindPowerPlant("ВЕС-1", 8.0, 12.0);
        System.out.println("26. Станції (прибуток за день при 4000): СЕС=" + solar.calculateDailyProfit(4000) + ", ВЕС=" + wind.calculateDailyProfit(4000));

        AbstractEmployee emp1 = new SalariedEmployee(1, "Олена", 0.195, 30000.0, 5000.0);
        AbstractEmployee emp2 = new HourlyContractor(2, "Максим", 0.195, 170, 200.0);
        System.out.println("27. Зарплати нетто: Олена=" + emp1.calculateNetSalary() + ", Максим=" + emp2.calculateNetSalary());

        AbstractSequence harmonic = new HarmonicSequence();
        AbstractSequence squares = new SquareNumbersSequence();
        System.out.println("28. Послідовності: гармонічна(5)=" + harmonic.sumFirstN(5) + ", квадрати(5)=" + squares.sumFirstN(5));

        AbstractTransaction tx1 = new DomesticTransfer("TX-1", 1000.0);
        AbstractTransaction tx2 = new CryptoTransfer("TX-2", 500.0, 15.0);
        System.out.println("29. Перекази (разом до списання): " + tx1.getTotalDebit() + ", " + tx2.getTotalDebit());

        Solid3D sphere = new Sphere3D("Сталь", 7850.0, 0.5);
        Solid3D cyl = new Cylinder3D("Сталь", 7850.0, 0.4, 1.0);
        System.out.println("30. 3D-тіла: маса кулі=" + sphere.getMassKg() + " кг, маса циліндра=" + cyl.getMassKg() + " кг");

        AbstractSensor press = new PressureSensor("Насос-1", 1.0, 6.0, 4.5, 1.0);
        AbstractSensor rad = new RadiationSensor("Сектор-Б", 0.0, 0.5, 0.8);
        System.out.println("31. Датчики: тиск тривога=" + press.isAlarmTriggered() + ", радіація тривога=" + rad.isAlarmTriggered());

        AbstractCompressor zip = new ZipCompressor();
        AbstractCompressor lzma = new UltraLzmaCompressor();
        System.out.println("32. Стиснення 10000 байт: ZIP=" + zip.estimateCompressedSize(10000) + ", LZMA=" + lzma.estimateCompressedSize(10000));

        DesktopPC pc = new DesktopPC(650, 5);
        pc.addPart(new ProcessorPart("Ryzen 7", 12000.0, 8, 105));
        pc.addPart(new VideoCardPart("RTX 4070", 26000.0, 12, 200));
        System.out.println("33. ПК стабільний (запас 20%): " + pc.isPowerSupplySafe());

        Spacecraft ship = new Spacecraft("Аврора", 50.0, 4);
        ship.addThruster(new ChemicalThruster("CHEM-1", 500.0, 1.8));
        ship.addThruster(new IonThruster("ION-1", 50.0, 0.05));
        System.out.println("34. Корабель: тяга=" + ship.getTotalThrustKn() + " кН, прискорення=" + ship.getInitialAccelerationMs2() + " м/с^2");

        LandPlot plot = new LandPlot(1000.0, 5);
        plot.addStructure(new RectangleShape("Сірий", 20.0, 15.0));
        plot.addStructure(new CircleShape("Зелений", 5.0));
        System.out.println("35. Ділянка: вільний газон=" + plot.getFreeGreenArea() + " м^2");

        InvestmentPortfolio portfolio = new InvestmentPortfolio("Олег", 5);
        portfolio.addAsset(new GovernmentBond("OVDP-1", 50000.0, 0.155));
        portfolio.addAsset(new DividendStock("AAPL", 100000.0, 0.10, 0.02, 0.18));
        System.out.println("36. Портфель: вартість=" + portfolio.getTotalInvested() + ", річний дохід=" + portfolio.getTotalAnnualReturn());

        RaidParty party = new RaidParty("Хронителі", 5);
        party.addMember(new TankWarrior("Брам", 500, 80));
        party.addMember(new ArcaneMage("Ельра", 220, 95, 140));
        System.out.println("37. Загін готовий до рейду (складність 300): " + party.isReadyForRaid(300));

        SmartLab lab = new SmartLab(new EmergencySiren(), 3);
        lab.addSensor(press);
        lab.addSensor(rad);
        lab.runDiagnostics();

        SignalProcessor processor = new SignalProcessor(new AbstractFilter[]{
                new AmplifierFilter(2.0),
                new ClippingFilter(5.0)
        });
        double[] processed = processor.process(new double[]{1.0, 3.0, -4.0});
        System.out.println("39. Сигнал після обробки: " + Arrays.toString(processed));
        System.out.println("40. Усі 40 завдань виконано.");
    }
}

final class ImmutableGeoPoint {
    private final double latitude;
    private final double longitude;

    public ImmutableGeoPoint(double latitude, double longitude) {
        this.latitude = Math.max(-90.0, Math.min(90.0, latitude));
        this.longitude = Math.max(-180.0, Math.min(180.0, longitude));
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public ImmutableGeoPoint shift(double dLat, double dLon) {
        return new ImmutableGeoPoint(this.latitude + dLat, this.longitude + dLon);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "(%.4f, %.4f)", latitude, longitude);
    }
}

class LabMeasurement {
    private final String experimentName;
    private final double[] samples;

    public LabMeasurement(String experimentName, double[] samples) {
        this.experimentName = (experimentName == null || experimentName.trim().isEmpty()) ? "Без назви" : experimentName;
        this.samples = (samples == null) ? new double[0] : Arrays.copyOf(samples, samples.length);
    }

    public double[] getSamples() {
        return Arrays.copyOf(samples, samples.length);
    }

    @Override
    public String toString() {
        return experimentName + ": " + Arrays.toString(samples);
    }
}

class CryptoVault {
    private final String walletAddress;
    private final String secretRecoveryPhrase;
    private double btcBalance;
    private boolean locked;

    public CryptoVault(String walletAddress, String secretRecoveryPhrase, double initialBtc) {
        this.walletAddress = walletAddress;
        this.secretRecoveryPhrase = secretRecoveryPhrase;
        this.btcBalance = Math.max(0.0, initialBtc);
        this.locked = true;
    }

    public boolean unlock(String phrase) {
        if (secretRecoveryPhrase != null && secretRecoveryPhrase.equals(phrase)) {
            locked = false;
            return true;
        }
        return false;
    }

    public void lock() {
        locked = true;
    }

    public boolean sendBtc(double amount, String destination) {
        if (locked || amount <= 0.0 || btcBalance < amount || destination == null || destination.trim().isEmpty()) {
            return false;
        }
        btcBalance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return "Wallet[" + walletAddress + ", locked=" + locked + ", btc=" + btcBalance + "]";
    }
}

class ClosedInterval {
    private double start;
    private double end;

    public ClosedInterval(double start, double end) {
        resize(start, end);
    }

    public final void resize(double newStart, double newEnd) {
        if (newStart > newEnd) {
            this.start = newEnd;
            this.end = newStart;
        } else {
            this.start = newStart;
            this.end = newEnd;
        }
    }

    public double getLength() {
        return end - start;
    }

    public double getMidpoint() {
        return (start + end) / 2.0;
    }

    public boolean overlaps(ClosedInterval other) {
        if (other == null) {
            return false;
        }
        return this.start <= other.end && other.start <= this.end;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "[%.2f; %.2f] (центр: %.2f, довжина: %.2f)", start, end, getMidpoint(), getLength());
    }
}

final class RgbColor {
    private final int red;
    private final int green;
    private final int blue;

    public RgbColor(int red, int green, int blue) {
        this.red = clamp(red);
        this.green = clamp(green);
        this.blue = clamp(blue);
    }

    private static int clamp(int val) {
        return Math.max(0, Math.min(255, val));
    }

    public String toHex() {
        return String.format("#%02X%02X%02X", red, green, blue);
    }

    public RgbColor invert() {
        return new RgbColor(255 - red, 255 - green, 255 - blue);
    }

    public RgbColor mixWith(RgbColor other) {
        if (other == null) {
            return this;
        }
        return new RgbColor((red + other.red) / 2, (green + other.green) / 2, (blue + other.blue) / 2);
    }

    @Override
    public String toString() {
        return "RGB(" + red + ", " + green + ", " + blue + ")";
    }
}

class HighSecuritySafe {
    private final int pinCode;
    private double storedCash;
    private int failedAttempts;
    private boolean permanentlyBlocked;

    public HighSecuritySafe(int pinCode, double initialCash) {
        this.pinCode = pinCode;
        this.storedCash = Math.max(0.0, initialCash);
    }

    private boolean checkAccess(int enteredPin) {
        if (permanentlyBlocked) {
            return false;
        }
        if (enteredPin != pinCode) {
            failedAttempts++;
            if (failedAttempts >= 3) {
                permanentlyBlocked = true;
            }
            return false;
        }
        failedAttempts = 0;
        return true;
    }

    public boolean putCash(int pin, double amount) {
        if (!checkAccess(pin) || amount <= 0.0) {
            return false;
        }
        storedCash += amount;
        return true;
    }

    public boolean takeCash(int pin, double amount) {
        if (!checkAccess(pin) || amount <= 0.0 || storedCash < amount) {
            return false;
        }
        storedCash -= amount;
        return true;
    }

    public double getCash() {
        return storedCash;
    }
}

class EncapsulatedPolynomial {
    private final double[] coeffs;

    public EncapsulatedPolynomial(double[] coeffs) {
        if (coeffs == null || coeffs.length == 0) {
            this.coeffs = new double[]{0.0};
        } else {
            this.coeffs = Arrays.copyOf(coeffs, coeffs.length);
        }
    }

    public int getDegree() {
        return coeffs.length - 1;
    }

    public double getCoefficient(int power) {
        if (power < 0 || power >= coeffs.length) {
            return 0.0;
        }
        return coeffs[power];
    }

    public double evaluate(double x) {
        double result = 0.0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            result = result * x + coeffs[i];
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("P(x) = ");
        for (int i = 0; i < coeffs.length; i++) {
            if (i > 0) {
                sb.append(" + ");
            }
            sb.append(coeffs[i]);
            if (i > 0) {
                sb.append("*x^").append(i);
            }
        }
        return sb.toString();
    }
}

class MedicalRecord {
    private final String patientId;
    private final String fullName;
    private final int bloodGroup;
    private final boolean rhPositive;
    private final String[] allergies;

    public MedicalRecord(String patientId, String fullName, int bloodGroup, boolean rhPositive, String[] allergies) {
        this.patientId = patientId;
        this.fullName = fullName;
        this.bloodGroup = (bloodGroup >= 1 && bloodGroup <= 4) ? bloodGroup : 1;
        this.rhPositive = rhPositive;
        this.allergies = (allergies == null) ? new String[0] : Arrays.copyOf(allergies, allergies.length);
    }

    public String[] getAllergies() {
        return Arrays.copyOf(allergies, allergies.length);
    }

    public boolean hasAllergyTo(String substance) {
        if (substance == null) {
            return false;
        }
        for (String item : allergies) {
            if (substance.equalsIgnoreCase(item)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        String roman;
        switch (bloodGroup) {
            case 2:
                roman = "II (A)";
                break;
            case 3:
                roman = "III (B)";
                break;
            case 4:
                roman = "IV (AB)";
                break;
            default:
                roman = "I (0)";
                break;
        }
        String rh = rhPositive ? "Rh+" : "Rh-";
        return fullName + " [" + patientId + "], група: " + roman + " " + rh + ", алергії: " + Arrays.toString(allergies);
    }
}

class Point2D {
    private double x;
    private double y;

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setLocation(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanceTo(Point2D other) {
        if (other == null) {
            return 0.0;
        }
        return Math.hypot(this.x - other.x, this.y - other.y);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "(%.2f, %.2f)", x, y);
    }
}

class CompositeCircle {
    private final Point2D center;
    private final double radius;

    public CompositeCircle(double centerX, double centerY, double radius) {
        this.center = new Point2D(centerX, centerY);
        this.radius = Math.max(0.0, radius);
    }

    public boolean containsPoint(Point2D p) {
        return p != null && center.distanceTo(p) <= radius;
    }

    @Override
    public String toString() {
        return "Circle[center=" + center + ", r=" + radius + "]";
    }
}

class Engine {
    private final String fuelType;
    private final int volumeCc;
    private int rpm;
    private boolean started;

    public Engine(String fuelType, int volumeCc) {
        this.fuelType = fuelType;
        this.volumeCc = Math.max(50, volumeCc);
    }

    public void start() {
        started = true;
        rpm = 800;
    }

    public void stop() {
        started = false;
        rpm = 0;
    }

    public boolean isStarted() {
        return started;
    }

    public void setRpm(int rpm) {
        if (started) {
            this.rpm = Math.max(800, rpm);
        }
    }

    @Override
    public String toString() {
        return "Engine[" + fuelType + ", " + volumeCc + "cc, rpm=" + rpm + ", started=" + started + "]";
    }
}

class Automobile {
    private final String model;
    private double speed;
    private final Engine engine;

    public Automobile(String model, String fuelType, int volumeCc) {
        this.model = model;
        this.engine = new Engine(fuelType, volumeCc);
    }

    public void startEngine() {
        engine.start();
    }

    public void accelerate(double deltaSpeed) {
        if (!engine.isStarted() || deltaSpeed <= 0.0) {
            return;
        }
        speed += deltaSpeed;
        engine.setRpm(800 + (int) (speed * 25));
    }

    @Override
    public String toString() {
        return model + " (speed=" + speed + ", " + engine + ")";
    }
}

class Battery {
    private final int capacityMah;
    private int chargePercent;

    public Battery(int capacityMah, int chargePercent) {
        this.capacityMah = Math.max(100, capacityMah);
        this.chargePercent = Math.max(0, Math.min(100, chargePercent));
    }

    public void drain(int percent) {
        if (percent > 0) {
            chargePercent = Math.max(0, chargePercent - percent);
        }
    }

    public void charge(int percent) {
        if (percent > 0) {
            chargePercent = Math.min(100, chargePercent + percent);
        }
    }

    public int getChargePercent() {
        return chargePercent;
    }

    @Override
    public String toString() {
        return capacityMah + "mAh (" + chargePercent + "%)";
    }
}

class Display {
    private final double diagonalInches;
    private int brightnessPercent;

    public Display(double diagonalInches, int brightnessPercent) {
        this.diagonalInches = diagonalInches;
        this.brightnessPercent = Math.max(10, Math.min(100, brightnessPercent));
    }

    public int getBrightnessPercent() {
        return brightnessPercent;
    }

    @Override
    public String toString() {
        return diagonalInches + "\" (" + brightnessPercent + "% яркість)";
    }
}

class SmartDevice {
    private final String name;
    private final Battery battery;
    private final Display display;
    private boolean poweredOn = true;

    public SmartDevice(String name, int mah, int charge, double diag, int brightness) {
        this.name = name;
        this.battery = new Battery(mah, charge);
        this.display = new Display(diag, brightness);
    }

    public void watchVideo(int minutes) {
        if (!poweredOn || minutes <= 0) {
            return;
        }
        int stepLoss = (display.getBrightnessPercent() > 70) ? 2 : 1;
        int intervals = Math.max(1, minutes / 10);
        battery.drain(intervals * stepLoss);
        if (battery.getChargePercent() == 0) {
            poweredOn = false;
        }
    }

    @Override
    public String toString() {
        return name + " [on=" + poweredOn + ", " + battery + ", " + display + "]";
    }
}

class LineSegment {
    private final Point2D start;
    private final Point2D end;

    public LineSegment(Point2D start, Point2D end) {
        this.start = (start == null) ? new Point2D(0, 0) : new Point2D(start.getX(), start.getY());
        this.end = (end == null) ? new Point2D(0, 0) : new Point2D(end.getX(), end.getY());
    }

    public double getLength() {
        return start.distanceTo(end);
    }

    public Point2D getMidpoint() {
        return new Point2D((start.getX() + end.getX()) / 2.0, (start.getY() + end.getY()) / 2.0);
    }

    @Override
    public String toString() {
        return start + " -> " + end;
    }
}

class BankAccount {
    private final String iban;
    private double balance;

    public BankAccount(String iban, double balance) {
        this.iban = iban;
        this.balance = Math.max(0.0, balance);
    }

    public void deposit(double amount) {
        if (amount > 0.0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0.0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }
}

class PlasticCard {
    private final String cardNumber;
    private final String expiryDate;
    private final BankAccount linkedAccount;
    private boolean blocked;

    public PlasticCard(String cardNumber, String expiryDate, BankAccount linkedAccount) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.linkedAccount = linkedAccount;
    }

    public boolean payAtTerminal(double amount) {
        if (blocked || linkedAccount == null) {
            return false;
        }
        return linkedAccount.withdraw(amount);
    }
}

class WeaponItem {
    private final String name;
    private final int bonusDamage;
    private int durability;

    public WeaponItem(String name, int bonusDamage, int durability) {
        this.name = name;
        this.bonusDamage = Math.max(0, bonusDamage);
        this.durability = Math.max(0, Math.min(100, durability));
    }

    public int useWeapon() {
        if (durability <= 0) {
            return 0;
        }
        durability = Math.max(0, durability - 10);
        return bonusDamage;
    }
}

class HeroCharacter {
    private final String nickname;
    private final int baseStrength;
    private WeaponItem equippedWeapon;

    public HeroCharacter(String nickname, int baseStrength) {
        this.nickname = nickname;
        this.baseStrength = baseStrength;
    }

    public void equip(WeaponItem newWeapon) {
        this.equippedWeapon = newWeapon;
    }

    public void unequip() {
        this.equippedWeapon = null;
    }

    public int attack() {
        int weaponBonus = (equippedWeapon != null) ? equippedWeapon.useWeapon() : 0;
        return baseStrength + weaponBonus;
    }
}

class DeliveryAddress {
    private final String city;
    private final String street;
    private final int postOfficeNumber;

    public DeliveryAddress(String city, String street, int postOfficeNumber) {
        this.city = city;
        this.street = street;
        this.postOfficeNumber = Math.max(1, postOfficeNumber);
    }

    @Override
    public String toString() {
        return city + ", вул. " + street + ", відділення №" + postOfficeNumber;
    }
}

class ParcelOrder {
    private final String orderId;
    private final double weightKg;
    private DeliveryAddress destination;
    private boolean shipped;

    public ParcelOrder(String orderId, double weightKg, DeliveryAddress destination) {
        this.orderId = orderId;
        this.weightKg = Math.max(0.1, weightKg);
        this.destination = destination;
    }

    public boolean changeDestination(DeliveryAddress newAddress) {
        if (shipped || newAddress == null) {
            return false;
        }
        this.destination = newAddress;
        return true;
    }

    public void markAsShipped() {
        this.shipped = true;
    }

    @Override
    public String toString() {
        return orderId + " (" + weightKg + " кг, shipped=" + shipped + ") -> " + destination;
    }
}

class TemperatureSensor {
    private double currentTemp;

    public TemperatureSensor(double currentTemp) {
        this.currentTemp = currentTemp;
    }

    public double getCurrentTemp() {
        return currentTemp;
    }
}

class HeatingUnit {
    private final double powerKw;
    private boolean heatingOn;

    public HeatingUnit(double powerKw) {
        this.powerKw = powerKw;
    }

    public void setHeatingOn(boolean heatingOn) {
        this.heatingOn = heatingOn;
    }

    public boolean isHeatingOn() {
        return heatingOn;
    }
}

class ClimateController {
    private final TemperatureSensor sensor;
    private final HeatingUnit heatingUnit;
    private final double targetTemp;

    public ClimateController(TemperatureSensor sensor, HeatingUnit heatingUnit, double targetTemp) {
        this.sensor = sensor;
        this.heatingUnit = heatingUnit;
        this.targetTemp = targetTemp;
    }

    public void regulate() {
        double current = sensor.getCurrentTemp();
        if (current < targetTemp - 0.5) {
            heatingUnit.setHeatingOn(true);
        } else if (current >= targetTemp) {
            heatingUnit.setHeatingOn(false);
        }
    }

    @Override
    public String toString() {
        return "Target=" + targetTemp + ", current=" + sensor.getCurrentTemp() + ", heating=" + heatingUnit.isHeatingOn();
    }
}

class Polyline {
    private final Point2D[] vertices;
    private int count;

    public Polyline(int capacity) {
        this.vertices = new Point2D[Math.max(2, capacity)];
    }

    public void addVertex(double x, double y) {
        if (count < vertices.length) {
            vertices[count++] = new Point2D(x, y);
        }
    }

    public double getTotalLength() {
        double sum = 0.0;
        for (int i = 1; i < count; i++) {
            sum += vertices[i - 1].distanceTo(vertices[i]);
        }
        return sum;
    }

    public double getClosedPerimeter() {
        if (count < 2) {
            return 0.0;
        }
        return getTotalLength() + vertices[count - 1].distanceTo(vertices[0]);
    }
}

class OrderItem {
    private final String productName;
    private final double unitPrice;
    private int quantity;

    public OrderItem(String productName, double unitPrice, int quantity) {
        this.productName = productName;
        this.unitPrice = Math.max(0.0, unitPrice);
        this.quantity = Math.max(1, quantity);
    }

    public String getProductName() {
        return productName;
    }

    public void addQuantity(int qty) {
        if (qty > 0) {
            this.quantity += qty;
        }
    }

    public double getItemTotal() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return "  " + productName + " x" + quantity + " = " + getItemTotal();
    }
}

class ShoppingOrder {
    private final OrderItem[] items;
    private int itemCount;

    public ShoppingOrder(int maxItems) {
        this.items = new OrderItem[Math.max(1, maxItems)];
    }

    public void addItem(String name, double price, int qty) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getProductName().equals(name)) {
                items[i].addQuantity(qty);
                return;
            }
        }
        if (itemCount < items.length) {
            items[itemCount++] = new OrderItem(name, price, qty);
        }
    }

    public double calculateGrandTotal() {
        double total = 0.0;
        for (int i = 0; i < itemCount; i++) {
            total += items[i].getItemTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Чек:\n");
        for (int i = 0; i < itemCount; i++) {
            sb.append(items[i]).append("\n");
        }
        sb.append("Разом: ").append(calculateGrandTotal());
        return sb.toString();
    }
}

class BookItem {
    private final String title;
    private final String author;
    private final int pages;

    public BookItem(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = Math.max(1, pages);
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return "\"" + title + "\" (" + author + ", " + pages + " стор.)";
    }
}

class Bookshelf {
    private final String genre;
    private final BookItem[] books;
    private int bookCount;

    public Bookshelf(String genre, int capacity) {
        this.genre = genre;
        this.books = new BookItem[Math.max(1, capacity)];
    }

    public boolean putBook(BookItem book) {
        if (book == null || bookCount >= books.length) {
            return false;
        }
        books[bookCount++] = book;
        return true;
    }

    public BookItem findLongestBook() {
        BookItem best = null;
        for (int i = 0; i < bookCount; i++) {
            if (best == null || books[i].getPages() > best.getPages()) {
                best = books[i];
            }
        }
        return best;
    }

    public int getTotalPagesOnShelf() {
        int sum = 0;
        for (int i = 0; i < bookCount; i++) {
            sum += books[i].getPages();
        }
        return sum;
    }
}

class AudioTrack {
    private final String title;
    private final String artist;
    private final int durationSeconds;

    public AudioTrack(String title, String artist, int durationSeconds) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = Math.max(0, durationSeconds);
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public String formattedDuration() {
        return String.format("%02d:%02d", durationSeconds / 60, durationSeconds % 60);
    }

    @Override
    public String toString() {
        return "  " + artist + " - " + title + " [" + formattedDuration() + "]";
    }
}

class Playlist {
    private final String name;
    private final AudioTrack[] tracks;
    private int trackCount;

    public Playlist(String name, int capacity) {
        this.name = name;
        this.tracks = new AudioTrack[Math.max(1, capacity)];
    }

    public void addTrack(AudioTrack track) {
        if (track != null && trackCount < tracks.length) {
            tracks[trackCount++] = track;
        }
    }

    public int getTotalDurationSeconds() {
        int sum = 0;
        for (int i = 0; i < trackCount; i++) {
            sum += tracks[i].getDurationSeconds();
        }
        return sum;
    }

    @Override
    public String toString() {
        int total = getTotalDurationSeconds();
        StringBuilder sb = new StringBuilder("Плейлист \"" + name + "\":\n");
        for (int i = 0; i < trackCount; i++) {
            sb.append(tracks[i]).append("\n");
        }
        sb.append("Загальна тривалість: ").append(total / 60).append(" хв ").append(total % 60).append(" сек");
        return sb.toString();
    }
}

class ServerNode {
    private final String ipAddress;
    private final int totalRamGb;
    private int usedRamGb;
    private final boolean online;

    public ServerNode(String ipAddress, int totalRamGb, int usedRamGb, boolean online) {
        this.ipAddress = ipAddress;
        this.totalRamGb = Math.max(1, totalRamGb);
        this.usedRamGb = Math.max(0, Math.min(this.totalRamGb, usedRamGb));
        this.online = online;
    }

    public boolean isOnline() {
        return online;
    }

    public int getFreeRamGb() {
        return totalRamGb - usedRamGb;
    }

    public boolean allocate(int ramGb) {
        if (!online || ramGb <= 0 || getFreeRamGb() < ramGb) {
            return false;
        }
        usedRamGb += ramGb;
        return true;
    }
}

class DataCenterCluster {
    private final String clusterLocation;
    private final ServerNode[] nodes;
    private int nodeCount;

    public DataCenterCluster(String clusterLocation, int capacity) {
        this.clusterLocation = clusterLocation;
        this.nodes = new ServerNode[Math.max(1, capacity)];
    }

    public void addNode(ServerNode node) {
        if (node != null && nodeCount < nodes.length) {
            nodes[nodeCount++] = node;
        }
    }

    public boolean deployContainer(int requiredRamGb) {
        for (int i = 0; i < nodeCount; i++) {
            if (nodes[i].allocate(requiredRamGb)) {
                return true;
            }
        }
        return false;
    }
}

class CourseModule {
    private final String topic;
    private final int lectureHours;
    private final int practiceHours;
    private final double maxScore;

    public CourseModule(String topic, int lectureHours, int practiceHours, double maxScore) {
        this.topic = topic;
        this.lectureHours = Math.max(0, lectureHours);
        this.practiceHours = Math.max(0, practiceHours);
        this.maxScore = Math.max(0.0, maxScore);
    }

    public int getTotalHours() {
        return lectureHours + practiceHours;
    }

    public double getMaxScore() {
        return maxScore;
    }
}

class UniversityCourse {
    private final String courseTitle;
    private final CourseModule[] modules;
    private int moduleCount;

    public UniversityCourse(String courseTitle, int capacity) {
        this.courseTitle = courseTitle;
        this.modules = new CourseModule[Math.max(1, capacity)];
    }

    public void addModule(CourseModule module) {
        if (module != null && moduleCount < modules.length) {
            modules[moduleCount++] = module;
        }
    }

    public double getEctsCredits() {
        int hours = 0;
        for (int i = 0; i < moduleCount; i++) {
            hours += modules[i].getTotalHours();
        }
        return hours / 30.0;
    }

    public boolean isMaxScoreExact100() {
        double sum = 0.0;
        for (int i = 0; i < moduleCount; i++) {
            sum += modules[i].getMaxScore();
        }
        return Math.abs(sum - 100.0) < 1e-6;
    }
}

class TrainCarriage {
    private final int carriageNumber;
    private final String type;
    private final int totalSeats;
    private int occupiedSeats;

    public TrainCarriage(int carriageNumber, String type, int totalSeats, int occupiedSeats) {
        this.carriageNumber = carriageNumber;
        this.type = type;
        this.totalSeats = Math.max(1, totalSeats);
        this.occupiedSeats = Math.max(0, Math.min(this.totalSeats, occupiedSeats));
    }

    public int getCarriageNumber() {
        return carriageNumber;
    }

    public int getFreeSeats() {
        return totalSeats - occupiedSeats;
    }

    public boolean book(int count) {
        if (count <= 0 || getFreeSeats() < count) {
            return false;
        }
        occupiedSeats += count;
        return true;
    }
}

class PassengerTrain {
    private final String route;
    private final TrainCarriage[] carriages;
    private int carriageCount;

    public PassengerTrain(String route, int capacity) {
        this.route = route;
        this.carriages = new TrainCarriage[Math.max(1, capacity)];
    }

    public void attachCarriage(TrainCarriage c) {
        if (c != null && carriageCount < carriages.length) {
            carriages[carriageCount++] = c;
        }
    }

    public int getTotalFreeSeats() {
        int sum = 0;
        for (int i = 0; i < carriageCount; i++) {
            sum += carriages[i].getFreeSeats();
        }
        return sum;
    }

    public boolean bookTicketsInCarriage(int carriageNumber, int seatsToBook) {
        for (int i = 0; i < carriageCount; i++) {
            if (carriages[i].getCarriageNumber() == carriageNumber) {
                return carriages[i].book(seatsToBook);
            }
        }
        return false;
    }
}

class LinearEquation {
    private final double a;
    private final double b;
    private final double c;

    public LinearEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public boolean isSatisfiedBy(double x, double y) {
        return Math.abs((a * x + b * y) - c) < 1e-6;
    }
}

class EquationSystem {
    private final LinearEquation[] equations;
    private int count;

    public EquationSystem(int capacity) {
        this.equations = new LinearEquation[Math.max(1, capacity)];
    }

    public void addEquation(LinearEquation eq) {
        if (eq != null && count < equations.length) {
            equations[count++] = eq;
        }
    }

    public boolean checkSolution(double x, double y) {
        for (int i = 0; i < count; i++) {
            if (!equations[i].isSatisfiedBy(x, y)) {
                return false;
            }
        }
        return true;
    }
}

abstract class AbstractShape {
    private final String color;

    public AbstractShape(String color) {
        this.color = (color == null || color.trim().isEmpty()) ? "Білий" : color;
    }

    public String getColor() {
        return color;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s[color=%s, S=%.2f, P=%.2f]", getClass().getSimpleName(), color, getArea(), getPerimeter());
    }
}

class CircleShape extends AbstractShape {
    private final double radius;

    public CircleShape(String color, double radius) {
        super(color);
        this.radius = Math.max(0.0, radius);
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

class RectangleShape extends AbstractShape {
    private final double width;
    private final double height;

    public RectangleShape(String color, double width, double height) {
        super(color);
        this.width = Math.max(0.0, width);
        this.height = Math.max(0.0, height);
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

abstract class AbstractPowerPlant {
    private final String stationName;
    protected final double baseCapacityMw;

    public AbstractPowerPlant(String stationName, double baseCapacityMw) {
        this.stationName = stationName;
        this.baseCapacityMw = Math.max(0.0, baseCapacityMw);
    }

    public abstract double generateMegawatts();

    public double calculateDailyProfit(double tariffPerMwh) {
        return generateMegawatts() * 24.0 * tariffPerMwh;
    }
}

class SolarPowerPlant extends AbstractPowerPlant {
    private final double sunIntensityFactor;

    public SolarPowerPlant(String stationName, double baseCapacityMw, double sunIntensityFactor) {
        super(stationName, baseCapacityMw);
        this.sunIntensityFactor = Math.max(0.0, Math.min(1.0, sunIntensityFactor));
    }

    @Override
    public double generateMegawatts() {
        return baseCapacityMw * sunIntensityFactor;
    }
}

class WindPowerPlant extends AbstractPowerPlant {
    private final double windSpeedMs;

    public WindPowerPlant(String stationName, double baseCapacityMw, double windSpeedMs) {
        super(stationName, baseCapacityMw);
        this.windSpeedMs = windSpeedMs;
    }

    @Override
    public double generateMegawatts() {
        if (windSpeedMs < 3.0 || windSpeedMs > 25.0) {
            return 0.0;
        }
        return baseCapacityMw * Math.min(1.0, windSpeedMs / 12.0);
    }
}

abstract class AbstractEmployee {
    private final int id;
    private final String name;
    protected final double taxRate;

    public AbstractEmployee(int id, String name, double taxRate) {
        this.id = id;
        this.name = name;
        this.taxRate = Math.max(0.0, Math.min(0.9, taxRate));
    }

    public abstract double calculateGrossSalary();

    public final double calculateNetSalary() {
        return calculateGrossSalary() * (1.0 - taxRate);
    }
}

class SalariedEmployee extends AbstractEmployee {
    private final double monthlySalary;
    private final double bonus;

    public SalariedEmployee(int id, String name, double taxRate, double monthlySalary, double bonus) {
        super(id, name, taxRate);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateGrossSalary() {
        return monthlySalary + bonus;
    }
}

class HourlyContractor extends AbstractEmployee {
    private final int hoursWorked;
    private final double hourlyRate;

    public HourlyContractor(int id, String name, double taxRate, int hoursWorked, double hourlyRate) {
        super(id, name, taxRate);
        this.hoursWorked = Math.max(0, hoursWorked);
        this.hourlyRate = Math.max(0.0, hourlyRate);
    }

    @Override
    public double calculateGrossSalary() {
        int regular = Math.min(160, hoursWorked);
        int overtime = Math.max(0, hoursWorked - 160);
        return regular * hourlyRate + overtime * hourlyRate * 1.5;
    }
}

abstract class AbstractSequence {
    private final String title;

    public AbstractSequence(String title) {
        this.title = title;
    }

    public abstract double getTerm(int index);

    public double sumFirstN(int n) {
        double sum = 0.0;
        for (int i = 1; i <= n; i++) {
            sum += getTerm(i);
        }
        return sum;
    }
}

class HarmonicSequence extends AbstractSequence {
    public HarmonicSequence() {
        super("Гармонічна");
    }

    @Override
    public double getTerm(int index) {
        return 1.0 / index;
    }
}

class SquareNumbersSequence extends AbstractSequence {
    public SquareNumbersSequence() {
        super("Квадрати");
    }

    @Override
    public double getTerm(int index) {
        return (double) index * index;
    }
}

abstract class AbstractTransaction {
    private final String txId;
    protected final double amount;

    public AbstractTransaction(String txId, double amount) {
        this.txId = txId;
        this.amount = Math.max(0.0, amount);
    }

    public abstract double calculateCommission();

    public final double getTotalDebit() {
        return amount + calculateCommission();
    }
}

class DomesticTransfer extends AbstractTransaction {
    public DomesticTransfer(String txId, double amount) {
        super(txId, amount);
    }

    @Override
    public double calculateCommission() {
        return Math.max(5.0, amount * 0.005);
    }
}

class CryptoTransfer extends AbstractTransaction {
    private final double networkGasFee;

    public CryptoTransfer(String txId, double amount, double networkGasFee) {
        super(txId, amount);
        this.networkGasFee = Math.max(0.0, networkGasFee);
    }

    @Override
    public double calculateCommission() {
        return networkGasFee;
    }
}

abstract class Solid3D {
    private final String materialName;
    private final double densityKgPerM3;

    public Solid3D(String materialName, double densityKgPerM3) {
        this.materialName = materialName;
        this.densityKgPerM3 = Math.max(0.0, densityKgPerM3);
    }

    public abstract double getVolume();

    public abstract double getSurfaceArea();

    public final double getMassKg() {
        return densityKgPerM3 * getVolume();
    }
}

class Sphere3D extends Solid3D {
    private final double radius;

    public Sphere3D(String materialName, double densityKgPerM3, double radius) {
        super(materialName, densityKgPerM3);
        this.radius = Math.max(0.0, radius);
    }

    @Override
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    @Override
    public double getSurfaceArea() {
        return 4.0 * Math.PI * radius * radius;
    }
}

class Cylinder3D extends Solid3D {
    private final double radius;
    private final double height;

    public Cylinder3D(String materialName, double densityKgPerM3, double radius, double height) {
        super(materialName, densityKgPerM3);
        this.radius = Math.max(0.0, radius);
        this.height = Math.max(0.0, height);
    }

    @Override
    public double getVolume() {
        return Math.PI * radius * radius * height;
    }

    @Override
    public double getSurfaceArea() {
        return 2.0 * Math.PI * radius * (radius + height);
    }
}

abstract class AbstractSensor {
    private final String location;
    private final double minSafe;
    private final double maxSafe;

    public AbstractSensor(String location, double minSafe, double maxSafe) {
        this.location = location;
        this.minSafe = minSafe;
        this.maxSafe = maxSafe;
    }

    public abstract double readValue();

    public abstract String getUnit();

    public final boolean isAlarmTriggered() {
        double v = readValue();
        return v < minSafe || v > maxSafe;
    }
}

class PressureSensor extends AbstractSensor {
    private final double rawPressure;
    private final double factor;

    public PressureSensor(String location, double minSafe, double maxSafe, double rawPressure, double factor) {
        super(location, minSafe, maxSafe);
        this.rawPressure = rawPressure;
        this.factor = factor;
    }

    @Override
    public double readValue() {
        return rawPressure * factor;
    }

    @Override
    public String getUnit() {
        return "бар";
    }
}

class RadiationSensor extends AbstractSensor {
    private final double doseRate;

    public RadiationSensor(String location, double minSafe, double maxSafe, double doseRate) {
        super(location, minSafe, maxSafe);
        this.doseRate = doseRate;
    }

    @Override
    public double readValue() {
        return doseRate;
    }

    @Override
    public String getUnit() {
        return "мкЗв/год";
    }
}

abstract class AbstractCompressor {
    private final String algorithmName;

    public AbstractCompressor(String algorithmName) {
        this.algorithmName = algorithmName;
    }

    public abstract int estimateCompressedSize(int originalSizeBytes);

    public double getCompressionRatio(int originalSizeBytes) {
        if (originalSizeBytes <= 0) {
            return 0.0;
        }
        return 1.0 - ((double) estimateCompressedSize(originalSizeBytes) / originalSizeBytes);
    }
}

class ZipCompressor extends AbstractCompressor {
    public ZipCompressor() {
        super("ZIP");
    }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        return (int) Math.round(originalSizeBytes * 0.55);
    }
}

class UltraLzmaCompressor extends AbstractCompressor {
    public UltraLzmaCompressor() {
        super("LZMA");
    }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        return (int) Math.round(originalSizeBytes * 0.30) + 128;
    }
}

abstract class AbstractPcPart {
    private final String model;
    private final double priceUah;

    public AbstractPcPart(String model, double priceUah) {
        this.model = model;
        this.priceUah = Math.max(0.0, priceUah);
    }

    public abstract int getPowerConsumptionWatts();
}

class ProcessorPart extends AbstractPcPart {
    private final int cores;
    private final int watts;

    public ProcessorPart(String model, double priceUah, int cores, int watts) {
        super(model, priceUah);
        this.cores = cores;
        this.watts = watts;
    }

    @Override
    public int getPowerConsumptionWatts() {
        return watts;
    }
}

class VideoCardPart extends AbstractPcPart {
    private final int vramGb;
    private final int watts;

    public VideoCardPart(String model, double priceUah, int vramGb, int watts) {
        super(model, priceUah);
        this.vramGb = vramGb;
        this.watts = watts;
    }

    @Override
    public int getPowerConsumptionWatts() {
        return watts;
    }
}

class DesktopPC {
    private final int psuMaxWatts;
    private final AbstractPcPart[] parts;
    private int count;

    public DesktopPC(int psuMaxWatts, int maxParts) {
        this.psuMaxWatts = psuMaxWatts;
        this.parts = new AbstractPcPart[Math.max(1, maxParts)];
    }

    public void addPart(AbstractPcPart part) {
        if (part != null && count < parts.length) {
            parts[count++] = part;
        }
    }

    public boolean isPowerSupplySafe() {
        int totalWatts = 0;
        for (int i = 0; i < count; i++) {
            totalWatts += parts[i].getPowerConsumptionWatts();
        }
        return totalWatts * 1.2 <= psuMaxWatts;
    }
}

abstract class AbstractThruster {
    private final String thrusterId;

    public AbstractThruster(String thrusterId) {
        this.thrusterId = thrusterId;
    }

    public abstract double getThrustKn();

    public abstract double getFuelBurnRate();
}

class ChemicalThruster extends AbstractThruster {
    private final double thrustKn;
    private final double burnRate;

    public ChemicalThruster(String thrusterId, double thrustKn, double burnRate) {
        super(thrusterId);
        this.thrustKn = thrustKn;
        this.burnRate = burnRate;
    }

    @Override
    public double getThrustKn() {
        return thrustKn;
    }

    @Override
    public double getFuelBurnRate() {
        return burnRate;
    }
}

class IonThruster extends AbstractThruster {
    private final double thrustKn;
    private final double burnRate;

    public IonThruster(String thrusterId, double thrustKn, double burnRate) {
        super(thrusterId);
        this.thrustKn = thrustKn;
        this.burnRate = burnRate;
    }

    @Override
    public double getThrustKn() {
        return thrustKn;
    }

    @Override
    public double getFuelBurnRate() {
        return burnRate;
    }
}

class Spacecraft {
    private final String shipName;
    private final double dryMassTons;
    private final AbstractThruster[] thrusters;
    private int count;

    public Spacecraft(String shipName, double dryMassTons, int capacity) {
        this.shipName = shipName;
        this.dryMassTons = Math.max(0.1, dryMassTons);
        this.thrusters = new AbstractThruster[Math.max(1, capacity)];
    }

    public void addThruster(AbstractThruster t) {
        if (t != null && count < thrusters.length) {
            thrusters[count++] = t;
        }
    }

    public double getTotalThrustKn() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += thrusters[i].getThrustKn();
        }
        return sum;
    }

    public double getInitialAccelerationMs2() {
        return getTotalThrustKn() / dryMassTons;
    }
}

class LandPlot {
    private final double totalPlotAreaM2;
    private final AbstractShape[] structures;
    private int count;

    public LandPlot(double totalPlotAreaM2, int capacity) {
        this.totalPlotAreaM2 = Math.max(1.0, totalPlotAreaM2);
        this.structures = new AbstractShape[Math.max(1, capacity)];
    }

    private double getOccupiedArea() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += structures[i].getArea();
        }
        return sum;
    }

    public boolean addStructure(AbstractShape s) {
        if (s == null || count >= structures.length) {
            return false;
        }
        if (getOccupiedArea() + s.getArea() > totalPlotAreaM2 * 0.6) {
            return false;
        }
        structures[count++] = s;
        return true;
    }

    public double getFreeGreenArea() {
        return Math.max(0.0, totalPlotAreaM2 - getOccupiedArea());
    }
}

abstract class AbstractAsset {
    private final String ticker;
    protected final double investedAmount;

    public AbstractAsset(String ticker, double investedAmount) {
        this.ticker = ticker;
        this.investedAmount = Math.max(0.0, investedAmount);
    }

    public double getInvestedAmount() {
        return investedAmount;
    }

    public abstract double calculateAnnualReturn();
}

class GovernmentBond extends AbstractAsset {
    private final double couponRate;

    public GovernmentBond(String ticker, double investedAmount, double couponRate) {
        super(ticker, investedAmount);
        this.couponRate = couponRate;
    }

    @Override
    public double calculateAnnualReturn() {
        return investedAmount * couponRate;
    }
}

class DividendStock extends AbstractAsset {
    private final double growthRate;
    private final double dividendYield;
    private final double taxRate;

    public DividendStock(String ticker, double investedAmount, double growthRate, double dividendYield, double taxRate) {
        super(ticker, investedAmount);
        this.growthRate = growthRate;
        this.dividendYield = dividendYield;
        this.taxRate = taxRate;
    }

    @Override
    public double calculateAnnualReturn() {
        double gross = investedAmount * (growthRate + dividendYield);
        return gross * (1.0 - taxRate);
    }
}

class InvestmentPortfolio {
    private final String investorName;
    private final AbstractAsset[] assets;
    private int count;

    public InvestmentPortfolio(String investorName, int capacity) {
        this.investorName = investorName;
        this.assets = new AbstractAsset[Math.max(1, capacity)];
    }

    public void addAsset(AbstractAsset asset) {
        if (asset != null && count < assets.length) {
            assets[count++] = asset;
        }
    }

    public double getTotalInvested() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += assets[i].getInvestedAmount();
        }
        return sum;
    }

    public double getTotalAnnualReturn() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += assets[i].calculateAnnualReturn();
        }
        return sum;
    }
}

abstract class AbstractHeroUnit {
    private final String name;
    protected int hp;

    public AbstractHeroUnit(String name, int hp) {
        this.name = name;
        this.hp = Math.max(1, hp);
    }

    public abstract int getCombatPower();

    public abstract String getRole();
}

class TankWarrior extends AbstractHeroUnit {
    private final int armor;

    public TankWarrior(String name, int hp, int armor) {
        super(name, hp);
        this.armor = armor;
    }

    @Override
    public int getCombatPower() {
        return hp / 2 + armor * 3;
    }

    @Override
    public String getRole() {
        return "Tank";
    }
}

class ArcaneMage extends AbstractHeroUnit {
    private final int intellect;
    private final int spellPower;

    public ArcaneMage(String name, int hp, int intellect, int spellPower) {
        super(name, hp);
        this.intellect = intellect;
        this.spellPower = spellPower;
    }

    @Override
    public int getCombatPower() {
        return intellect * 2 + spellPower;
    }

    @Override
    public String getRole() {
        return "Mage";
    }
}

class RaidParty {
    private final String guildName;
    private final AbstractHeroUnit[] members;
    private int memberCount;

    public RaidParty(String guildName, int capacity) {
        this.guildName = guildName;
        this.members = new AbstractHeroUnit[Math.max(1, capacity)];
    }

    public void addMember(AbstractHeroUnit unit) {
        if (unit != null && memberCount < members.length) {
            members[memberCount++] = unit;
        }
    }

    public boolean isReadyForRaid(int dungeonDifficulty) {
        boolean hasTank = false;
        int totalPower = 0;
        for (int i = 0; i < memberCount; i++) {
            if ("Tank".equals(members[i].getRole())) {
                hasTank = true;
            }
            totalPower += members[i].getCombatPower();
        }
        return hasTank && totalPower > dungeonDifficulty;
    }
}

class EmergencySiren {
    private boolean sounding;

    public void activate() {
        sounding = true;
    }

    public boolean isSounding() {
        return sounding;
    }
}

class SmartLab {
    private final EmergencySiren siren;
    private final AbstractSensor[] sensors;
    private int count;

    public SmartLab(EmergencySiren siren, int capacity) {
        this.siren = siren;
        this.sensors = new AbstractSensor[Math.max(1, capacity)];
    }

    public void addSensor(AbstractSensor sensor) {
        if (sensor != null && count < sensors.length) {
            sensors[count++] = sensor;
        }
    }

    public void runDiagnostics() {
        boolean anyAlarm = false;
        for (int i = 0; i < count; i++) {
            if (sensors[i].isAlarmTriggered()) {
                anyAlarm = true;
            }
        }
        if (anyAlarm && siren != null) {
            siren.activate();
        }
        System.out.println("38. Лабораторія: тривога=" + anyAlarm + ", сирена=" + (siren != null && siren.isSounding()));
    }
}

abstract class AbstractFilter {
    private final String filterName;

    public AbstractFilter(String filterName) {
        this.filterName = filterName;
    }

    public abstract double processSample(double x);
}

class AmplifierFilter extends AbstractFilter {
    private final double gain;

    public AmplifierFilter(double gain) {
        super("Amplifier");
        this.gain = gain;
    }

    @Override
    public double processSample(double x) {
        return x * gain;
    }
}

class ClippingFilter extends AbstractFilter {
    private final double threshold;

    public ClippingFilter(double threshold) {
        super("Clipping");
        this.threshold = Math.abs(threshold);
    }

    @Override
    public double processSample(double x) {
        return Math.max(-threshold, Math.min(threshold, x));
    }
}

class SignalProcessor {
    private final AbstractFilter[] pipeline;

    public SignalProcessor(AbstractFilter[] pipeline) {
        this.pipeline = (pipeline == null) ? new AbstractFilter[0] : Arrays.copyOf(pipeline, pipeline.length);
    }

    public double[] process(double[] signal) {
        double[] copy = (signal == null) ? new double[0] : Arrays.copyOf(signal, signal.length);
        for (int i = 0; i < copy.length; i++) {
            double val = copy[i];
            for (AbstractFilter filter : pipeline) {
                if (filter != null) {
                    val = filter.processSample(val);
                }
            }
            copy[i] = val;
        }
        return copy;
    }
}