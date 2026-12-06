package semester1.practice02.homework;

public class Task1CurrencyExchange {
    public static void main(String[] args) {
        double usdAmount = 250.0;
        final double EXCHANGE_RATE = 41.25;
        final double COMMISSION_PERCENT = 1.5;

        double totalUah = usdAmount * EXCHANGE_RATE;
        double commission = totalUah * COMMISSION_PERCENT / 100;
        double finalUah = totalUah - commission;
        long cashUah = Math.round(finalUah);

        System.out.println("===== КВИТАНЦІЯ ОБМІНУ =====");
        System.out.println("Сума до обміну: " + usdAmount + " USD");
        System.out.println("Курс валют: " + EXCHANGE_RATE + " UAH/USD");
        System.out.println("Нараховано до комісії: " + totalUah + " UAH");
        System.out.printf("Комісія банку (1.5%%): %.2f UAH%n", commission);
        System.out.printf("Чиста сума до видачі: %.2f UAH%n", finalUah);
        System.out.println("До видачі готівкою: " + cashUah + " UAH");
        System.out.println("============================");
    }
}
