package ex_4;

public class DiscountCalculator {

    // 1. По типу клиента (String)
    public static double calculateDiscount(double price, String customerType) {
        return switch (customerType.toLowerCase()) {
            case "vip" -> price * 0.30;
            case "regular" -> price * 0.10;
            case "new" -> price * 0.05;
            default -> 0;
        };
    }

    // 2. По количеству покупок
    public static double calculateDiscount(double price, int purchaseCount) {
        if (purchaseCount >= 100) return price * 0.20;
        if (purchaseCount >= 50) return price * 0.15;
        if (purchaseCount >= 10) return price * 0.10;
        return 0;
    }

    // 3. По промокоду
    public static double calculateDiscount(double price, String promoCode, boolean isFirstOrder) {
        double discount = 0;
        if ("SAVE10".equals(promoCode)) discount = price * 0.10;
        if ("SAVE20".equals(promoCode)) discount = price * 0.20;
        if (isFirstOrder) discount += price * 0.05;
        return Math.min(discount, price * 0.50);
    }

    // 4. По возрасту клиента (дополнительная перегрузка)
    public static double calculateDiscount(double price, int age, String season) {
        double discount = 0;

        // Скидка по возрасту
        if (age >= 65) {
            discount += price * 0.15;
            System.out.print("Пенсионная скидка 15% ");
        } else if (age <= 18) {
            discount += price * 0.10;
            System.out.print("Молодёжная скидка 10% ");
        } else if (age >= 55) {
            discount += price * 0.05;
            System.out.print("Предпенсионная скидка 5% ");
        }

        // Сезонная скидка
        switch (season.toLowerCase()) {
            case "зима":
                discount += price * 0.20;
                System.out.print("+ зимняя распродажа 20%");
                break;
            case "лето":
                discount += price * 0.15;
                System.out.print("+ летний сезон 15%");
                break;
            case "осень":
            case "весна":
                discount += price * 0.05;
                System.out.print("+ сезонная скидка 5%");
                break;
            default:
                break;
        }

        System.out.println();
        return Math.min(discount, price * 0.50);
    }

    public static void main(String[] args) {
        double price = 10000.0;

        System.out.println("=== Перегрузка 1: по типу клиента ===");
        System.out.println("Скидка VIP-клиента: " + calculateDiscount(price, "vip") + " руб.");
        System.out.println("Скидка Regular-клиента: " + calculateDiscount(price, "regular") + " руб.");
        System.out.println("Скидка New-клиента: " + calculateDiscount(price, "new") + " руб.");

        System.out.println("\n=== Перегрузка 2: по количеству покупок ===");
        System.out.println("Скидка за 75 покупок: " + calculateDiscount(price, 75) + " руб.");
        System.out.println("Скидка за 100 покупок: " + calculateDiscount(price, 100) + " руб.");
        System.out.println("Скидка за 5 покупок: " + calculateDiscount(price, 5) + " руб.");

        System.out.println("\n=== Перегрузка 3: по промокоду ===");
        System.out.println("Скидка SAVE20 + первый заказ: " +
                calculateDiscount(price, "SAVE20", true) + " руб.");
        System.out.println("Скидка SAVE10 без первого заказа: " +
                calculateDiscount(price, "SAVE10", false) + " руб.");

        System.out.println("\n=== Перегрузка 4: по возрасту и сезону ===");
        System.out.print("Клиент 70 лет, зима: ");
        System.out.println("Итого: " + calculateDiscount(price, 70, "зима") + " руб.");

        System.out.print("Клиент 16 лет, лето: ");
        System.out.println("Итого: " + calculateDiscount(price, 16, "лето") + " руб.");

        System.out.print("Клиент 30 лет, осень: ");
        System.out.println("Итого: " + calculateDiscount(price, 30, "осень") + " руб.");

        System.out.print("Клиент 60 лет, весна: ");
        System.out.println("Итого: " + calculateDiscount(price, 60, "весна") + " руб.");

        System.out.print("Клиент 80 лет, лето: ");
        System.out.println("Итого: " + calculateDiscount(price, 80, "лето") + " руб.");
    }
}