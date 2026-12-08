package semester1.practice09.homework;
import java.util.Arrays;

public class Practice09 {

    public static void main(String[] args) {
        System.out.println("ПРАКТИЧНА РОБОТА №9\n");

        double[] externalData = {12.5, 98.4, 45.1};
        LabMeasurement measurement = new LabMeasurement("Аналіз ґрунту", externalData);
        System.out.println("До зміни зовнішнього масиву: " + measurement);

        externalData[0] = -999.9;
        System.out.println("Після зміни зовнішнього масиву: " + measurement + "\n");

        CompositeCircle circle = new CompositeCircle(0.0, 0.0, 5.0);
        Point2D testPoint = new Point2D(3.0, 4.0);
        System.out.println(circle);
        System.out.println("Точка " + testPoint + " всередині кола: " + circle.containsPoint(testPoint) + "\n");

        ShoppingOrder order = new ShoppingOrder(5);
        order.addItem("Монітор 27\"", 7500.0, 1);
        order.addItem("Клавіатура", 1200.0, 2);
        System.out.println(order + "\n");

        AbstractShape s1 = new CircleShape("Червоний", 4.0);
        AbstractShape s2 = new RectangleShape("Синій", 3.0, 6.0);
        System.out.println(s1);
        System.out.println(s2 + "\n");

        DesktopPC pc = new DesktopPC(500);
        pc.addPart(new ProcessorPart("Intel Core i5", 12000.0, 6, 65));
        pc.addPart(new VideoCardPart("NVIDIA RTX 4060", 15000.0, 8, 115));
        System.out.println(pc);
        System.out.println("Запас потужності БЖ: " + (pc.isPsuSufficient() ? "так" : "ні"));
    }
}

class LabMeasurement {
    private final String experimentName;
    private final double[] samples;

    public LabMeasurement(String experimentName, double[] samples) {
        this.experimentName = (experimentName == null || experimentName.isBlank()) ? "Без назви" : experimentName;
        if (samples == null) {
            this.samples = new double[0];
        } else {
            this.samples = Arrays.copyOf(samples, samples.length);
        }
    }

    public double[] getSamples() {
        return Arrays.copyOf(this.samples, this.samples.length);
    }

    @Override
    public String toString() {
        return String.format("LabMeasurement{experiment='%s', samples=%s}", experimentName, Arrays.toString(samples));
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

    public double distanceTo(Point2D other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return String.format("(%.1f; %.1f)", x, y);
    }
}

class CompositeCircle {
    private double radius;
    private final Point2D center;

    public CompositeCircle(double centerX, double centerY, double radius) {
        this.center = new Point2D(centerX, centerY);
        this.radius = Math.max(0.1, radius);
    }

    public boolean containsPoint(Point2D p) {
        return center.distanceTo(p) <= radius;
    }

    @Override
    public String toString() {
        return String.format("CompositeCircle[center=%s, radius=%.1f]", center, radius);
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

    public double getItemTotal() {
        return unitPrice * quantity;
    }

    public String getProductName() {
        return productName;
    }

    public void addQuantity(int qty) {
        this.quantity += qty;
    }

    @Override
    public String toString() {
        return String.format("%s x%d = %.2f грн", productName, quantity, getItemTotal());
    }
}

class ShoppingOrder {
    private final OrderItem[] items;
    private int itemCount;

    public ShoppingOrder(int maxCapacity) {
        this.items = new OrderItem[maxCapacity];
        this.itemCount = 0;
    }

    public boolean addItem(String name, double price, int qty) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getProductName().equalsIgnoreCase(name)) {
                items[i].addQuantity(qty);
                return true;
            }
        }
        if (itemCount < items.length) {
            items[itemCount++] = new OrderItem(name, price, qty);
            return true;
        }
        return false;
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
        StringBuilder sb = new StringBuilder("Замовлення:\n");
        for (int i = 0; i < itemCount; i++) {
            sb.append(i + 1).append(". ").append(items[i]).append("\n");
        }
        sb.append(String.format("Разом: %.2f грн", calculateGrandTotal()));
        return sb.toString();
    }
}

abstract class AbstractShape {
    private String color;

    public AbstractShape(String color) {
        this.color = (color == null || color.isBlank()) ? "Прозорий" : color;
    }

    public String getColor() {
        return color;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    public double getAreaToPerimeterRatio() {
        double p = getPerimeter();
        return (p > 0) ? getArea() / p : 0.0;
    }

    @Override
    public String toString() {
        return String.format("%s [колір='%s', S=%.2f, P=%.2f]",
                getClass().getSimpleName(), color, getArea(), getPerimeter());
    }
}

class CircleShape extends AbstractShape {
    private final double radius;

    public CircleShape(String color, double radius) {
        super(color);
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
}

class RectangleShape extends AbstractShape {
    private final double width;
    private final double height;

    public RectangleShape(String color, double width, double height) {
        super(color);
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
}

abstract class AbstractPcPart {
    private final String model;
    private final double priceUah;

    public AbstractPcPart(String model, double priceUah) {
        this.model = model;
        this.priceUah = Math.max(0.0, priceUah);
    }

    public String getModel() {
        return model;
    }

    public double getPriceUah() {
        return priceUah;
    }

    public abstract int getPowerConsumptionWatts();

    @Override
    public String toString() {
        return String.format("%s (%s) - %.2f грн, %dW",
                getClass().getSimpleName(), model, priceUah, getPowerConsumptionWatts());
    }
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
    private int partCount;

    public DesktopPC(int psuMaxWatts) {
        this.psuMaxWatts = psuMaxWatts;
        this.parts = new AbstractPcPart[10];
        this.partCount = 0;
    }

    public boolean addPart(AbstractPcPart part) {
        if (part != null && partCount < parts.length) {
            parts[partCount++] = part;
            return true;
        }
        return false;
    }

    public int getTotalPowerWatts() {
        int total = 0;
        for (int i = 0; i < partCount; i++) {
            total += parts[i].getPowerConsumptionWatts();
        }
        return total;
    }

    public boolean isPsuSufficient() {
        return psuMaxWatts >= getTotalPowerWatts() * 1.20;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Конфігурація ПК:\n");
        sb.append("БЖ: ").append(psuMaxWatts).append("W\n");
        for (int i = 0; i < partCount; i++) {
            sb.append("- ").append(parts[i]).append("\n");
        }
        sb.append("Споживання: ").append(getTotalPowerWatts()).append("W");
        return sb.toString();
    }
}