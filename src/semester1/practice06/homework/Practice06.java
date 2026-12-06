package semester1.practice06.homework;

public class Practice06 {
    public static void main(String[] args) {
        System.out.println("=== Тестування BankAccount ===");
        BankAccount account = new BankAccount("UA123456789", 1000.0, "Олександр");
        account.deposit(500.0);
        account.withdraw(200.0);
        System.out.println(account);

        System.out.println("\n=== Тестування Calculator ===");
        Calculator calc = new Calculator();
        System.out.println("10 + 5 = " + calc.add(10, 5));
        System.out.println("10 - 5 = " + calc.subtract(10, 5));
        System.out.println("10 * 5 = " + calc.multiply(10, 5));
        System.out.println("10 / 2 = " + calc.divide(10, 2));

        System.out.println("\n=== Тестування Car ===");
        Car car = new Car("Toyota", "Camry", 2021, 25000.0);
        car.startEngine();
        System.out.println(car);

        System.out.println("\n=== Тестування Product ===");
        Product product = new Product("Ноутбук", 30000.0, 2);
        System.out.println("Загальна вартість: " + product.getTotalCost());
        System.out.println(product);

        System.out.println("\n=== Тестування Rectangle ===");
        Rectangle rect = new Rectangle(5.0, 4.0);
        System.out.println("Площа: " + rect.getArea());
        System.out.println("Периметр: " + rect.getPerimeter());
        System.out.println(rect);

        System.out.println("\n=== Тестування Student ===");
        Student student = new Student("Іван", 101, 4.5);
        student.updateGrade(4.8);
        System.out.println(student);
    }
}